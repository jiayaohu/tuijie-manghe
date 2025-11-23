<template>
	<view class="swiper">
		<u-swiper :list="swiperlist" keyName="image" @change="e => current = e.current" height="562rpx"
			imgMode="scaleToFill" radius="0">
		</u-swiper>
		<view class="navbar flex items-center">
			<view class="navbar_left flex items-center" @click="_back()">
				<image :src="imgUrl + '5.png'" mode=""></image>
			</view>
			<view class="navbar_center">卡券详情</view>
		</view>
	</view>
	<view class="box1 flex items-center justify-between">
		<view class="">
			<view class="tit">{{ shopdetail.name || '' }}</view>
			<view class="price">
				<text>￥</text><text>{{ shopdetail.price || 0 }}</text><text>￥{{ shopdetail.lineationPrice || 0 }}</text>
			</view>
		</view>
		<view class="btn" @click="submit()">购买</view>
	</view>
	<view class="box2 flex items-center justify-between"
		@click="$nav(`/user/store/store?title=${shopdetail.businessName}&busId=${shopdetail.busId}`)">
		<view class="box2-tit">
			<view class="">{{ shopdetail.businessName }}</view>
			<view class="">{{ shopdetail.businessAddress }}</view>
		</view>
		<image :src="imgUrl + '17.png'" mode=""></image>
	</view>
	<view class="box3">
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">卡券详情</view>
		</view>
		<view>
			<image v-for="item, index in detailImgList" :src="item" mode="" />
		</view>
		<text style="font-size: 26rpx;color:#666;">{{ shopdetail.content }}</text>
		<!-- <u-parse :content="item.content"></u-parse> -->
	</view>
	<phone :phone="show" @phone1="phoneshow" />
</template>

<script>
export default {
	data() {
		return {
			show: false,
			id: '',
			imgUrl: this.$imgUrl,
			shopdetail: null,
			swiperlist: [
			],
			detailImgList: [],
		};
	},
	onShareAppMessage(res) {
		if (res.from === 'button') { // 来自页面内分享按钮
			console.log(res.target)
		}
		return {
			title: '卡券详情',
			path: `/user/couponDetail/couponDetail?scene=${uni.getStorageSync('userInfo').id}&id=${this.id}`
		}
	},
	onLoad(options) {
		this.id = options.id
		this.shopinit(options.id)
		wx.showShareMenu({
		  withShareTicket: true,
		  menus: ['shareAppMessage', 'shareTimeline']
		})

	},
	methods: {
		phoneshow(e) {
			this.show = e
		},
		submit() {
			let that=this
			if (!this.$phoennumber()) {
				this.show = true
				return
			}
			uni.showLoading({
				title: '拉起付款中...',
				mask: true
			})
			this.$http(this.$api.yonghu.payKq, { id: this.id }).then(res => {
				uni.hideLoading()
				if(res.code!=200){
					that.$toast(res.msg)
					return
				}
				let { appId, nonceStr, packageVal, paySign, signType, timeStamp } = res.data
				wx.requestPayment({
					timeStamp: timeStamp,
					nonceStr: nonceStr,
					package: packageVal,
					signType: signType,
					paySign: paySign,
					success(res) {
						that.$toast('支付成功')
					},
					fail(res) {
						that.$toast('放弃支付')
					}
				})
				// uni.requestPayment({
				// 	"provider": "wxpay",
				// 	"orderInfo": {
				// 		"appid": appId,  // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
				// 		"noncestr": nonceStr, // 随机字符串
				// 		"package": 'Sign=WXPay',        // 固定值
				// 		"prepayid": packageVal, // 统一下单订单号 
				// 		"timestamp": timeStamp,        // 时间戳（单位：秒）
				// 		"sign": paySign// 签名，这里用的 MD5/RSA 签名
				// 	},
				// 	success(res) { },
				// 	fail(e) { }
				// })
			})

		},
		_back() {
			let pages = getCurrentPages();
			if (pages[pages.length - 2]) {
				//如果有上一页，就返回上一页
				uni.navigateBack({
					delta: 1
				})
			} else {
				uni.reLaunch({
					url: "/user/index/index"
				});
			}
		},
		shopinit() {
			let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.commodity))
			objbox.url = objbox.url + `/${this.id}`
			this.$http(objbox, {}).then(res => {
				this.shopdetail = res.data
				this.swiperlist = res.data.coverImgList.map(item => { return { image: this.$imgRoute + item } })
				this.detailImgList = res.data.detailImgList.map(item => { return this.$imgRoute + item })
				console.log(this.swiperlist);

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
.swiper {
	// margin: 0 24rpx 30rpx;
	// width: 100%;
	height: 562rpx;
	position: relative;


	::v-deep .u-swiper {
		height: 562rpx !important;
	}

	.navbar {
		color: #fff;
		position: fixed;
		top: 100rpx;

		.navbar_center {
			font-size: 34rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #ffffff;
			margin-left: 236rpx;
		}

		.navbar_left {
			font-size: 28rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #2f3334;
			margin-left: 24rpx;

			image {
				width: 40rpx;
				height: 40rpx;
			}

			view {
				margin-right: 6rpx;
			}
		}
	}

}

.box1 {
	height: 170rpx;
	background: #ffffff;
	border-radius: 12rpx;
	margin: 18rpx 24rpx 24rpx;
	padding: 0 24rpx;
	box-sizing: border-box;

	.tit {
		max-width: 360rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		margin-bottom: 34rpx;
	}

	.price {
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
		}

		text:nth-child(3) {
			font-size: 26rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			text-decoration: line-through;
			color: #999999;
			margin-left: 12rpx;
		}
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
	}
}

.box2 {
	height: 138rpx;
	background: #ffffff;
	border-radius: 12rpx;
	margin: 0 24rpx;
	padding: 0 24rpx;
	box-sizing: border-box;

	.box2-tit {
		view:nth-child(1) {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
		}

		view:nth-child(2) {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #666666;
			margin-top: 12rpx;
		}
	}

	image {
		width: 42rpx;
		height: 42rpx;
	}
}

.box3 {
	background: #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 24rpx;
	box-sizing: border-box;

	.mg24 {
		margin-bottom: 24rpx;
	}

	.line {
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
}
</style>