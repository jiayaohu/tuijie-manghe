<template>
	<view :style="`background: url(${imgUrl}23.png);background-size: 100% 100%;
		background-repeat: no-repeat;`" class='headerbg'>
		<u-navbar title="商家" placeholder bgColor="transparent" leftIcon=" " :titleStyle="titleStyle" :fixed="false">
		</u-navbar>
		<view style="height: 37rpx;"></view>
		<view v-for="(item,index) in list" :key="index"
			@click="$nav(`/salesman/merchantDetails/merchantDetails?id=${item.id}&title=${item.name}`)">
			<view class="list-item flex items-center">
				<image :src="$imgRoute+imgsplit(item.img)" mode=""></image>
				<view class="flex flex-col">
					<text>{{item.name}}</text>
					<text>{{item.address}}</text>
				</view>
			</view>
		</view>
	</view>
	<!-- 新增商家 -->
	<image :src="imgUrl+'38.png'" mode="" class="addIcon" @click="$nav(`/salesman/addMerchant/addMerchant`)"></image>
	<!-- 账号 -->
	<!-- <image :src="imgUrl+'38.png'" mode="" class="addIcon" @click="$nav(`/salesman/accountNumber/accountNumber`)"></image> -->
	<view style="height: 190rpx;"></view>
	<tabbar :current="0" />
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
				pageNum: 1,
				pageSize: 10
			};
		},
		onReachBottom() {
			this.lower()
		},
		onShow() {
			console.log('我进来了');
			this.getList()
		},
		methods: {
			imgsplit(img){
				return img.split(",")[0]
			},
			lower() {
				this.pageNum++
				this.getList()
			},
			getList() {
				this.$http(this.$api.business.businessList, {
					pageNum: this.pageNum,
					pageSize: this.pageSize
				}).then(res => {
					if (res.data.rows) {
						if (this.pageNum != 1) {
							this.list = [...this.list, ...res.data.rows]
						} else {
							this.list = [...res.data.rows]
						}

					} else {
						if (this.pageNum != 1) {
							this.pageNum--
						}
					}
				})
			},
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

		image {
			width: 220rpx;
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 24rpx;
		}

		text:nth-child(1) {
			width: 252rpx;
			font-size: 36rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #333333;
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;
			margin-bottom: 24rpx;
		}

		text:nth-child(2) {
			width: 410rpx;
			font-size: 28rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #666666;
			overflow: hidden;
			text-overflow: ellipsis;
			display: -webkit-box;
			-webkit-box-orient: vertical;
			-webkit-line-clamp: 2;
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