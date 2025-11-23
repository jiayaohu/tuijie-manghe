<template>
	<navbar :title="'新增商家'" back @onBack="goBack"></navbar>
	<view class="contain">


		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">姓名</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.userName"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center" style="padding-bottom: 30rpx;">
			<view class="flex items-center">
				<view class="input1-tip2">手机号(账号)</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.phone"
						@change="change" type="number"></up-input></view>
			</view>
		</view>




	</view>
	<view class="footer">
		<view class="footer_contain" @click="submit()">
			<view class="footer_contain_btn">确定</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				info: {
					userName: '',
					phone: '',
				}
			};
		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			submit() {
				if (this.info.userName == "") {
					this.$toast('请输入姓名')
					return
				}
				if (this.info.phone == "") {
					this.$toast('请输入手机号(账号)')
					return
				}
				if (!this.$checkMobile(this.info.phone)) {
					this.$toast('请输入正确的手机号')
					return
				}
				uni.showLoading({
					mask: true,
					title: '提交中'
				})
				this.$http(this.$api.business.newAccount, this.info).then(res => {
					uni.hideLoading()
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					this.$toast(res.msg)
					setTimeout(() => {
						uni.navigateBack()
					}, 1000)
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
	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx 24rpx 1rpx;
		box-sizing: border-box;

		.tiptext {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
			margin-bottom: 24rpx;
		}

		.line {
			margin: 30rpx 0;
			height: 2rpx;
			background: #ededed;
		}

		.input1 {
			.input1-tip {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				margin-right: 114rpx;
			}

			.input1-con {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}

			image {
				width: 42rpx;
				height: 42rpx;
			}

			.input1-tip2 {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				margin-right: 54rpx;
			}
		}

		.ImgContain {
			// margin: 0 24rpx;
			width: 100%;
			display: flex;
			justify-content: flex-start;
			flex-wrap: wrap;

			.loopImg {
				position: relative;
				width: 204rpx;
				height: 202rpx;
				margin-right: 16rpx;
				margin-bottom: 22rpx;

				.imgcon {
					width: 204rpx;
					height: 202rpx;
					border-radius: 6rpx;


					.add:nth-of-type(3n+0) {

						margin-right: 0;

					}
				}

				.close {
					position: absolute;
					top: 0;
					right: 0;
					width: 34rpx;
					height: 32rpx;
					z-index: 10;
				}
			}

			.add {
				width: 204rpx;
				height: 202rpx;
			}

		}
	}

	.footer {
		position: fixed;
		bottom: 80rpx;

		.footer_contain {
			width: 750rpx;


			.footer_contain_btn {
				// width: 702rpx;
				margin: 0 24rpx;
				height: 90rpx;
				background: linear-gradient(270deg, #eb592b, #f09072);
				border-radius: 46rpx;
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Semibold;
				font-weight: 600;
				text-align: center;
				color: #ffffff;
				line-height: 90rpx;
			}
		}
	}
</style>