<template>
	<view class="swiper">
		<u-swiper :list="swiperlist" keyName="image" @change="e => current = e.current" height="562rpx"
			imgMode="scaleToFill" radius="0">
		</u-swiper>
		<view class="navbar flex items-center">
			<view class="navbar_left flex items-center" @click="_back()">
				<image :src="imgUrl + '5.png'" mode=""></image>
			</view>
			<!-- <view class="navbar_center">卡券详情</view> -->
		</view>
	</view>
	<view class="box1">
		<view class="box1-top flex items-center justify-between">
			<view class="box1-top-left">
				<text>{{ shopdetail.name || '' }} </text>
				<!-- <text>¥{{ shopdetail.price || '0' }}</text> -->
			</view>
			<!-- <view class="box1-top-right">
				2024.1.1前使用
			</view> -->
		</view>
		<view class="line"></view>
		<view class="box1-bottom flex items-center justify-between"
			@click="$nav(`/user/store/store?title=${shopdetail.businessName}&busId=${shopdetail.busId}`)">
			<view class="">
				<view class="tit">{{ shopdetail.businessName }}</view>
				<view class="price"> {{ shopdetail.businessAddress }}</view>
			</view>
			<!-- <view class="btn">转送</view> -->
		</view>
	</view>
	<view class="box3">
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">使用说明</view>
		</view>
		<!-- <view class="box3-text">请到门店后出示二维码给店员扫码核销</view> -->
		<!-- <view class="box3-code flex justify-center">
			<image :src="imgUrl+'12.png'" mode=""></image>
		</view> -->
		<view>
			<image v-for="item, index in detailImgList" :src="item" mode="" />
		</view>
		<text style="font-size: 26rpx;color:#666;">{{ shopdetail.content }}</text>
	</view>
	<view class="box4">
		<view class="box4-item flex items-center justify-between">
			<view class="">到期时间</view>
			<view class="">{{shopdetail.expiredTime.split(' ')[0]}}</view>
		</view>
		<view class="box4-item flex items-center justify-between">
			<view class="">领取时间</view>
			<!-- <view class="">{{shopdetail.lqTime.split(' ')[0]}}</view> -->
			<view class="">{{shopdetail.lqTime}}</view>
		</view>
		<view class="box4-item flex items-center justify-between">
			<view class="">兑换时间</view>
			<view class="">{{shopdetail.dhTime}}</view>
		</view>
	</view>
	<view class="button" v-if="!shopdetail.fwScore" @click="$nav(`/user/evaluate/evaluate?id=${this.id}`)">评价</view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				swiperlist: [],
				detailImgList: [],
				shopdetail: null,
			};
		},
		onLoad(options) {
			this.id = options.id
		},
		onShow() {
			this.shopinit()
		},
		methods: {
			_back() {
				uni.navigateBack()
			},
			shopinit() {
				let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.commodity1))
				objbox.url = objbox.url + `/${this.id}`
				this.$http(objbox, {}).then(res => {
					this.shopdetail = res.data
					this.swiperlist = res.data.coverImg.split(',').map(item => {
						return {
							image: this.$imgRoute + item
						}
					})
					this.detailImgList = res.data.detailImg.split(',').map(item => {
						return this.$imgRoute + item
					})
					console.log(this.swiperlist);


				})
			},
		}
	}
</script>

<style>
	page {
		background: #f6f7f8;
		padding-bottom: 44rpx;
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
		// height: 170rpx;
		background: #ffffff;
		border-radius: 12rpx;
		margin: 18rpx 24rpx 24rpx;
		padding: 0 24rpx;
		box-sizing: border-box;

		.box1-top {
			padding: 24rpx 0;
			box-sizing: border-box;

			.box1-top-left {
				text:nth-child(1) {
					font-size: 26rpx;
					font-family: PingFang SC, PingFang SC-Regular;
					font-weight: 400;
					color: #333333;
				}

				text:nth-child(2) {
					font-size: 26rpx;
					font-family: PingFang SC, PingFang SC-Regular;
					font-weight: 400;
					text-decoration: line-through;
					color: #999999;
				}
			}

			.box1-top-right {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}
		}

		.line {
			height: 2rpx;
			background: #f5f6f7;
		}

		.box1-bottom {
			padding: 24rpx 0;
			box-sizing: border-box;
		}

		.tit {
			max-width: 420rpx;
			font-size: 36rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #333333;
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;
			margin-bottom: 12rpx;
		}

		.price {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #666666;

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

	.box3 {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx;
		box-sizing: border-box;

		.box3-text {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #666666;
			margin-bottom: 24rpx;
			margin-left: 14rpx;
		}

		.box3-code {
			image {
				width: 234rpx;
				height: 234rpx;
				margin-bottom: 60rpx;
			}
		}

		.mg24 {
			margin-bottom: 12rpx;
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

	.box4 {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 0 24rpx;
		padding: 30rpx 24rpx 0;

		.box4-item {
			padding-bottom: 30rpx;
			box-sizing: border-box;

			view:nth-child(1) {
				font-size: 28rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}

			view:nth-child(2) {
				font-size: 28rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #333333;
			}
		}
	}

	.button {
		height: 90rpx;
		background: linear-gradient(270deg, #eb592b, #f09072);
		border-radius: 46rpx;
		margin: 24rpx 24rpx 0;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #ffffff;
		line-height: 90rpx;
	}
</style>