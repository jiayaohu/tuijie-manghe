<template>
	<view :style="`background: url(${imgUrl}23.png);background-size: 100% 100%;
		background-repeat: no-repeat;`" class='headerbg'>
		<u-navbar title="盲盒" placeholder bgColor="transparent" leftIcon=" " :titleStyle="titleStyle" :fixed="false">
		</u-navbar>
		<view style="height: 37rpx;"></view>
		<view v-for="(item, index) in list" :key="index" class="list-item" @click="godetail(item)">
			<view class="">
				<view class=" flex">
					<image :src="$imgRoute + item.coverImg" mode="" class="list-item-img1"></image>
					<view class="list-item-con flex flex-col">
						<view class="list-item-tit">{{ item.name }}</view>
						<!-- <view class="list-item-price flex items-center"><text>￥</text><text>55</text> <text>￥120</text>
						</view> -->
						<view class="list-item-time">{{ (item.expiredTime.split(" "))[0] }}到期</view>
					</view>
					<view class="flex flex-col items-end">
						<image :src="imgUrl + '47.png'" mode="" class="list-item-img2"
							@click.stop="item.show = !item.show">
						</image>
						<view class="btn" v-if="item.auditStatus == 0">审核中</view>
						<view class="btn" v-if="item.auditStatus == 1">审核通过</view>
						<view class="btn" v-if="item.auditStatus == 2">审核失败</view>
					</view>
				</view>
			</view>
			<view class="flex justify-between">
				<view class="flex flex-col">
					<view class="num flex items-center">
						<text>发行量：</text>
						<text>{{ item.hairNum || 0 }}</text>
					</view>
					<view class="num flex items-center">
						<text>预付：</text>
						<text>￥{{ item.prepayPrice || 0 }}</text>
					</view>
				</view>
				<view class="flex flex-col">
					<view class="num flex items-center">
						<text>已售：</text>
						<text>{{ item.sentNum || 0 }}</text>
					</view>
					<view class="num flex items-center">
						<text>已用：</text>
						<text>￥{{ item.usedPrice || 0 }}</text>
					</view>
				</view>
				<view class="flex flex-col">
					<view class="num flex items-center"
						@click.stop="$nav(`/business/soldUsers/soldUsers?type=0&status=0&id=${item.id}&currentstatus=${item.status}`)">
						<text>已兑：</text>
						<text>{{ item.redeNum || 0 }}</text>
					</view>

					<view class="num flex items-center"
						v-if="(new Date().getTime()) > (new Date(item.expiredTime).getTime())">
						<text>结余：</text>
						<text>￥{{ item.returnPrice || 0 }}</text>
					</view>
				</view>
			</view>
			<view class="editToast" v-if="item.show == true">
				<view class="" v-if="item.status == 1" @click="edit(item)">上架</view>
				<view class="" v-if="item.status == 0" @click="edit(item)">下架</view>
				<view class="" @click="del(item)">删除</view>
			</view>
		</view>
	</view>
	<!-- 新增商家 -->
	<image :src="imgUrl + '48.png'" mode="" class="addIcon" @click="scanCode"></image>
	<view style="height: 190rpx;"></view>
	<tabbar :current="1" />
</template>

<script>
	// import tabbar from '/salesman/components/tabbar/tabbar.vue'
	export default {
		components: {
			// tabbar
		},
		data() {
			return {
				imgUrl: this.$imgUrl,
				titleStyle: {
					"fontSize": "34rpx",
					"fontFamily": "PingFang SC, PingFang SC-Medium",
					"fontWeight": "500",
					"color": "#000000"
				},
				list: [],
				title: '麻辣香锅店铺',
				show: false,
				pageNum: 1,
				pageSize: 10
			};
		},
		onShow() {
			this.getList()
		},
		onReachBottom() {
			this.lower()
		},
		methods: {
			lower() {
				this.pageNum++
				this.getList()
			},
			getList() {
				this.$http(this.$api.business.commodityList, {
					pageNum: this.pageNum,
					pageSize: this.pageSize,
					type: 0
				}).then(res => {
					if (res.code != 200) {
						this.$toast(res.msg)
						return
					}
					if (res.data.rows) {
						let arr = []
						res.data.rows.map((item, index) => {
							item['show'] = false
							arr.push(item)
						})
						console.log('arr', arr);
						if (this.pageNum != 1) {

							this.list = [...this.list, ...arr]
						} else {
							this.list = [...arr]
						}

					} else {
						if (this.pageNum != 1) {
							this.pageNum--
						}
					}
				})
			},
			edit(item) {
				let status = item.status == 0 ? 1 : 0
				this.$http(this.$api.business.commodityEdit, {
					id: item.id,
					status
				}).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					this.$toast('修改成功')
					this.pageNum = 1
					this.list = []
					this.getList()
				})
			},
			del(item) {
				if ((new Date().getTime()) < (new Date(item.expiredTime).getTime())) {
					this.$toast('到期后才能删除商品')
					return
				}
				let objbox = JSON.parse(JSON.stringify(this.$api.business.commodityDel))
				objbox.url = objbox.url + `/${item.id}`
				this.$http(objbox).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					this.$toast('删除成功')
					this.pageNum = 1
					this.list = []
					this.getList()
				})
			},
			scanCode() {
				let that = this
				// $nav(`/business/scanCodePage/scanCodePage`)
				uni.scanCode({
					success: function(res) {
						console.log('条码类型：' + res.scanType);
						console.log('条码内容：' + res.result);
						this.address = res.result
						// verifyCode
						let objbox = JSON.parse(JSON.stringify(that.$api.yonghu.verifyCode))
						objbox.url = objbox.url + res.result
						that.$http(objbox, {}).then(res => {
							if (res.code == 200) {
								that.$nav(
									`/business/scanCodePage/scanCodePage?id=${res.data}&msg=${res.msg}`
								)
							} else {
								that.$toast(res.msg)

							}



						})
					}
				});
			},
			godetail(item){
				this.$nav(`/business/boxStatusDetail/boxStatusDetail?id=${item.id}`)
			
			}
		}
	}
</script>
<style>
	page {
		background: #fef8f2;
	}
</style>
<style lang="scss" scoped>
	.headerbg {
		min-height: 760rpx;
		// padding: 160rpx 0 0;
		// box-sizing: border-box;
	}

	.list-item {
		margin: 0 24rpx 24rpx;
		padding: 24rpx;
		box-sizing: border-box;
		background: #ffffff;
		border-radius: 12rpx;
		position: relative;

		.editToast {
			position: absolute;
			top: 48rpx;
			right: 24rpx;
			background: rgba(0, 0, 0, 0.70);
			border-radius: 12rpx;
			font-size: 28rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #ffffff;

			view {
				width: 196rpx;
				height: 88rpx;
				text-align: center;
				line-height: 88rpx;
				border-bottom: 2rpx solid rgba(255, 255, 255, 0.10);
			}
		}

		.list-item-con {
			margin-top: 54rpx;
		}

		.list-item-img1 {
			width: 220rpx;
			height: 220rpx;
			margin-right: 24rpx;
		}

		.list-item-tit {
			font-size: 36rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #333333;
		}

		.list-item-price {
			margin: 24rpx 0;

			text:nth-child(1) {
				font-size: 20rpx;
				font-family: DIN Alternate, DIN Alternate-Bold;
				font-weight: 700;
				color: #cc3138;
			}

			text:nth-child(2) {
				font-size: 40rpx;
				font-family: DIN Alternate, DIN Alternate-Bold;
				font-weight: 700;
				color: #cc3138;
				margin-right: 12rpx;
			}

			text:nth-child(3) {
				font-size: 26rpx;
				font-family: DIN Alternate, DIN Alternate-Bold;
				font-weight: 700;
				text-decoration: line-through;
				color: #999999;
			}
		}

		.list-item-time {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #666666;
			margin-top: 24rpx;
		}

		.list-item-img2 {
			width: 60rpx;
			height: 12rpx;
		}

		.btn {
			width: 196rpx;
			height: 78rpx;
			border: 2rpx solid #ed581d;
			border-radius: 12rpx;
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			text-align: center;
			color: #ed581d;
			line-height: 78rpx;
			margin-top: 114rpx;
			margin-left: 20rpx;
		}

	}

	.num {
		margin-top: 22rpx;
		// min-width: 110rpx;
		// text-align: left;

		text:nth-child(1) {

			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Bold;
			font-weight: 700;
			color: #999999;
		}

		text:nth-child(2) {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Bold;
			font-weight: 700;
			text-align: left;
			color: #333333;
		}
	}

	.addIcon {
		width: 92rpx;
		height: 92rpx;
		position: fixed;
		right: 24rpx;
		top: 1000rpx;
		z-index: 333;
	}
</style>