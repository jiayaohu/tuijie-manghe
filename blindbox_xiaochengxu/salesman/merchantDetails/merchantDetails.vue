<template>
	<navbar :title="tabTitle" back @onBack="goBack"></navbar>
	<view class="box1">
		<view class="flex items-center justify-between">
			<view class="text1">{{detail.name}}</view>
			<view class="text2">{{detail.score||0}}分</view>
		</view>
		<view class="address flex items-center justify-between">
			<view class="address-left flex items-center">
				<image :src="imgUrl+'20.png'" mode=""></image>
				<view class="">{{detail.address}}</view>
			</view>
		</view>
		<view class="address flex items-center justify-between">
			<view class="address-left flex items-center">
				<image :src="imgUrl+'19.png'" mode=""></image>
				<view class="">{{detail.phone}}</view>
			</view>
		</view>
		<view class="line"></view>
		<view class="info flex items-center justify-between">
			<text class="">商圈</text>
			<text class="">{{detail.cityName}}-{{detail.shopName}}</text>
		</view>
		<view class="info flex items-center justify-between">
			<text class="">商户简称</text>
			<text class="">{{detail.nickName}}</text>
		</view>
		<view class="info flex items-center justify-between">
			<text class="">联系人</text>
			<text class="">{{detail.contact}}</text>
		</view>
		<view class="info flex items-center justify-between">
			<text class="">联系电话</text>
			<text class="">{{detail.phone}}</text>
		</view>
		<view class="info flex items-center justify-between" style="margin-bottom: 0;">
			<text class="">管理员手机号</text>
			<text class="">{{detail.managerPhone}}</text>
		</view>
	</view>
	<view class="box2 flex justify-between items-center">
		<view class="box2-num">
			<view class="box2-tit">盲盒</view>
			<view class="flex items-center justify-between">
				<view class="box2-count flex flex-col items-center">
					<text>兑换</text>
					<text>{{detail.boxExchange}}</text>
				</view>
				<image :src="imgUrl+'39.png'" mode="" class="box2-num-img"></image>
				<view class="box2-count flex flex-col items-center">
					<text>已售</text>
					<text>{{detail.boxSales}}</text>
				</view>
			</view>
		</view>
		<view class="box2-num">
			<view class="box2-tit">卡券</view>
			<view class="flex items-center justify-between">
				<view class="box2-count flex flex-col items-center">
					<text>兑换</text>
					<text>{{detail.cardExchange}}</text>
				</view>
				<image :src="imgUrl+'39.png'" mode="" class="box2-num-img"></image>
				<view class="box2-count flex flex-col items-center">
					<text>已售</text>
					<text>{{detail.cardSales}}</text>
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
				tabTitle: '',
				id: '',
				detail: null
			};
		},
		onLoad(options) {
			this.tabTitle = options.title
			this.id = options.id
		},
		onShow() {
			this.getdetail()
		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			getdetail() {
				let objbox = JSON.parse(JSON.stringify(this.$api.business.businessDetail))
				objbox.url = objbox.url + `/${this.id}`
				this.$http(objbox).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					this.detail = res.data
				})
			}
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
			margin-left: 48rpx;
			margin-bottom: 16rpx;
		}

		.text2 {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #ed581d;
		}

		.address {
			margin-bottom: 16rpx;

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

			.address-right {
				image {
					width: 56rpx;
					height: 56rpx;
				}
			}
		}

		.line {
			margin: 28rpx 0 40rpx;
			height: 2rpx;
			background: #f5f6f7;
		}

		.info {
			margin-bottom: 30rpx;

			text:nth-child(1) {
				font-size: 28rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}

			text:nth-child(2) {
				font-size: 28rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #333333;
			}
		}
	}

	.box2 {
		margin: 0 24rpx;

		.box2-num {
			width: 340rpx;
			height: 212rpx;
			background: linear-gradient(180deg, #ffd6c9 0%, #ffffff 50%);
			border-radius: 12rpx;
			padding: 24rpx 38rpx 34rpx 40rpx;
			box-sizing: border-box;

			.box2-num-img {
				width: 2rpx;
				height: 40rpx;
			}

			.box2-tit {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				margin-bottom: 24rpx;
			}

			.box2-count {
				text:nth-child(1) {
					font-size: 24rpx;
					font-family: PingFang SC, PingFang SC-Bold;
					font-weight: 700;
					color: #999999;
					margin-bottom: 12rpx;
				}

				text:nth-child(2) {
					font-size: 36rpx;
					font-family: DIN Alternate, DIN Alternate-Bold;
					font-weight: 700;
					color: #333333;
				}
			}
		}
	}
</style>