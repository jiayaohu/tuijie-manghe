<template>
	<videosee :video="video" :back="back"></videosee>
	<navbar back :title="title" @onBack="goBack"></navbar>
	<view class="box1" v-if="shopdetail">
		<view>
			<image style="width: 654rpx;height: 320rpx;border-radius: 12rpx;" :src="$imgRoute + shopdetail.imgList[0]"
				mode="scaleToFill" />
			<view class="flex"
				style="font-size: 26rpx;justify-content: space-around;padding:24rpx 0;border-bottom: 2rpx solid #f5f6f7;margin-bottom: 24rpx;">
				<view>服务：<span style="color: #ED581D;">{{ shopdetail.fwScore }}分</span></view>
				<view>环境：<span style="color: #ED581D;">{{ shopdetail.hjScore }}分</span></view>
				<view>一致性：<span style="color: #ED581D;">{{ shopdetail.yzxScore }}分</span></view>

			</view>
		</view>
		<view class="flex items-center justify-between">
			<view class="text1">{{ shopdetail.name || '' }}</view>
			<view class="address-right" @click="scbtn()">
				<image v-if="shopdetail.isCollect != 1" :src="imgUrl + '21.png'" mode=""></image>
				<image v-else :src="imgUrl + '21_active.png'" mode=""></image>
			</view>
		</view>
		<view class="address flex items-center justify-between">
			<view class="address-left flex items-center" @click="phonecall">
				<image :src="imgUrl + '19.png'" mode=""></image>
				<view class="">{{ shopdetail.managerPhone }}</view>
			</view>
		</view>
		<view class="address flex items-center justify-between">
			<view class="address-left flex items-center" @click="dw()">
				<image :src="imgUrl + '20.png'" mode=""></image>
				<view class="">{{ shopdetail.address }}</view>
			</view>
			<image @click="fxdw" style="width: 42rpx;height: 42rpx;" :src="imgUrl + 'fx.png'" mode="scaleToFill" />
		</view>

		<!-- <view class="line"></view> -->
		<!-- <view class="codecontanin">
			<view class="flex items-center justify-between">
				<view class="">
					<view class="mb24 flex items-center ">
						<image class="codecontanin-line" :src="imgUrl + '18.png'" mode=""></image>
						<view class="line-text">商家公众号</view>
					</view>
					<view class="code-img">
						<image :src="$imgRoute + shopdetail.gzhCode" mode=""></image>
					</view>

				</view>
				<view class="">
					<view class="mb24 flex items-center ">
						<image class="codecontanin-line" :src="imgUrl + '18.png'" mode=""></image>
						<view class="line-text">商家企业微信</view>
					</view>
					<view class="code-img">
						<image :src="$imgRoute + shopdetail.qywxCode" mode=""></image>
					</view>
				</view>
			</view>
		</view> -->
	</view>
	<view class="tip-text">在售卡券（{{ total }}）</view>
	<view class="margin24">
		<view v-for="(item, index) in list" :key="index" @click="tplink(item)">
			<view class="flex items-center list-item" v-if="item.price">
				<view style="position: relative;margin-right: 24rpx;" class="video"
					@click.stop.prevent="video = item.explainVideo ? $imgRoute + item.explainVideo : ''">
					<image :src="$imgRoute + (item.urlList ? item.urlList[0] : '')" mode=""></image>
					<view class="videobox" v-if="item.explainVideo">
						<image :src="imgUrl + 'bf.png'" mode="scaleToFill" /> 视频讲解
					</view>
				</view>
				<view class="">
					<view class="list-item-tit">{{ item.name }}</view>
					<view class="list-item-price">
						<text>￥</text>
						<text>{{ item.price }}</text>
						<text>￥{{ item.lineationPrice }}</text>
					</view>
					<view class="list-item-address">{{ item.businessAddress }}</view>
					<view class="btnright">
						<image :src="imgUrl + 'dw.png'" mode="scaleToFill" />
						{{ item.distance || 0 }}km
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			title: '',
			list: [],
			shopdetail: null,
			pageNum: 1,
			pageSize: 10,
			total: 0,
			video: ''
		};
	},
	onLoad(options) {
		this.busId = options.busId
		if (options.scene) {
			this.busId = options.scene
		}
		this.initshop()
		this.initshoplist()
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initshoplist()
	},
	methods: {
		back() {
			this.video = ''
		},
		fxdw() {
			console.log('2312312312', this.shopdetail.latitude, this.shopdetail.longitude);
			let that = this
			wx.getLocation({
				type: 'gcj02', //返回可以用于wx.openLocation的经纬度
				success(res) {
					const latitude = Number(that.shopdetail.latitude)
					const longitude = Number(that.shopdetail.longitude)
					uni.openLocation({
						latitude,
						longitude,
						scale: 18
					})
				}
			})


		},
		// scbtn1() {
		// 	that.$http(this.$api.yonghu.collectdel, { releId: this.busId }).then(res => {
		// 		that.$toast('取消收藏成功')

		// 	})
		// },
		scbtn() {
			if (this.shopdetail.isCollect == 1) {
				this.shopdetail.isCollect = 0
				this.$toast('取消收藏成功')
			} else {
				this.shopdetail.isCollect = 1
				this.$toast('收藏成功')
			}
			this.$http(this.$api.yonghu.collect, {
				releId: this.busId
			}).then(res => { })
		},
		tplink(item) {
			uni.navigateBack({
				delta: 1,
				success: function () {
					wx.redirectTo({
						url: `/user/couponDetail/couponDetail?id=${item.id}`,
					})
				}
			})

			// uni.navigateBack({delta:2})
		},
		goBack() {
			let pages = getCurrentPages();
			if (pages[pages.length - 2]) {
				//如果有上一页，就返回上一页
				wx.navigateBack({
					delta: 1
				})
			} else {
				uni.reLaunch({
					url: "/user/index/index"
				});
			}

		},
		phonecall() {
			console.log('123');
			uni.makePhoneCall({
				phoneNumber: this.shopdetail.phone //仅为示例
			});
		},
		dw() {
			uni.openLocation({
				latitude: this.shopdetail.latitude,
				longitude: this.shopdetail.longitude,
				success: function () {
					console.log('success');
				}
			});
		},
		initshoplist() {
			this.$http(this.$api.yonghu.type_list, {
				busId: this.busId,
				pageNum: this.pageNum,
				pageSize: this.pageSize,
				latitude: uni.getStorageSync('latitude'),
				longitude: uni.getStorageSync('longitude')
			}).then(res => {
				this.total = res.data.total
				if (res.data.rows.length > 0) {
					this.list = [...this.list, ...res.data.rows]
				} else {
					this.pageNum--
				}

			})

		},
		initshop() {
			let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.businessgetInfo))
			objbox.url = objbox.url + `/${this.busId}`
			this.$http(objbox, {}).then(res => {
				this.title = res.data.name
				this.shopdetail = res.data

			})
		},
	}
}
</script>

<style>
page {
	background: #f6f7f8;
}
</style>
<style lang="scss" scoped>
.box1 {
	background: #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 24rpx;
	box-sizing: border-box;

	.text1 {
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Medium;
		font-weight: 500;
		color: #333333;
		margin-bottom: 16rpx;
	}

	.text2 {
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Medium;
		font-weight: 500;
		color: #ed581d;
	}

	.address {
		margin-bottom: 12rpx;

		.address-left {
			image {
				width: 36rpx;
				height: 36rpx;
				margin-right: 12rpx;
			}

			view {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #666666;
			}
		}


	}

	.address-right {
		image {
			width: 56rpx;
			height: 56rpx;
		}
	}

	.line {
		margin: 28rpx 0 40rpx;
		height: 2rpx;
		background: #f5f6f7;
	}

	.codecontanin {
		margin: 0 44rpx;

		.mb24 {
			margin-bottom: 24rpx;
		}

		.codecontanin-line {
			width: 6rpx;
			height: 36rpx;
		}

		.line-text {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
			margin-left: 8rpx;
		}

		.code-img {
			image {
				width: 234rpx;
				height: 234rpx;
			}
		}
	}
}

.tip-text {
	font-size: 30rpx;
	font-family: PingFang SC, PingFang SC-Medium;
	font-weight: 500;
	color: #333333;
	margin: 24rpx;
}

.margin24 {
	margin: 0 24rpx;
}

.list-item {
	height: 268rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 0 24rpx;
	box-sizing: border-box;
	margin-top: 24rpx;
	position: relative;

	.videobox {
		position: absolute;
		width: 220rpx;
		height: 48rpx;
		bottom: 6rpx;
		background: rgba(0, 0, 0, 0.70);
		border-radius: 0rpx 0rpx 12rpx 12rpx;
		color: #FFF;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 22rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #ffffff;

		image {
			width: 32rpx;
			height: 32rpx;
		}
	}

	image {
		width: 220rpx;
		height: 220rpx;
		border-radius: 12rpx;

	}

	.list-item-tit {
		// width: 200rpx;
		width: 410rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		margin-bottom: 24rpx;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.list-item-price {
		margin-bottom: 24rpx;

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

	.list-item-address {
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		width: 268rpx;
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	.btnright {
		display: flex;
		align-items: center;
		position: absolute;
		right: 24rpx;
		bottom: 24rpx;

		image {
			width: 48rpx;
			height: 48rpx;
			margin-right: 14rpx;
		}

		font-size: 28rpx;
		font-family: PingFang SC,
		PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #666666;
	}
}
</style>