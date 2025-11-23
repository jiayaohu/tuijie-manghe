<template>
	<view :style="`background: url(${imgUrl}30.png);background-size: 100% 100%;
		background-repeat: no-repeat;`" class='headerbg'>
		<u-navbar title="我的收益" placeholder bgColor="transparent" leftIconSize="24px" leftIconColor="#fff"
			:titleStyle="titleStyle" :fixed="false" @leftClick="goback()">
		</u-navbar>
		<view class="contain flex items-center justify-between">
			<view class="flex flex-col">
				<view class="text1">可提现金额</view>
				<view class="text2"><text>￥</text><text>{{info.balance||0}}</text></view>
			</view>
			<view class="flex items-center flex-col">
				<view class="btn" style="margin-bottom:24rpx;" @click="show2 = true" v-if="type==1">充值</view>
				<view class="btn" @click="show = true">提现</view>
			</view>
		</view>
		<view class="contain2" :style="`padding-bottom:${list.length<=0?'100rpx':'0rpx'}`">
			<view class="mg24 flex items-center ">
				<image class="line" :src="imgUrl+'18.png'" mode=""></image>
				<view class="line-text">资金明细</view>
			</view>
			<view v-if="list.length<=0">
				<u-empty mode="list" marginTop="60" text="暂无资金明细"></u-empty>
			</view>
			<view class="" v-else>
				<view v-for="(item,index) in list" :key="index" class="list-item flex justify-between">
					<view class="list-item-left flex flex-col">
						<text v-if="item.type==0">{{type==0?'好友开盲盒':type==1?'发布盲盒':'开盲盒'}}</text>
						<text v-if="item.type==1">盲盒结余</text>
						<text v-if="item.type==2">兑换卡券</text>
						<text v-if="item.type==3">提现(审核中)</text>
						<text v-if="item.type==4">充值</text>
						<text v-if="item.type==5">兑换盲盒</text>
						<text>{{item.createdAt}}</text>
					</view>
					<view class="count" v-if="type==1">
						<text class="del" v-if="item.type==3||item.type==0">-{{item.price}}</text>
						<text v-else class="add">+{{item.price}}</text>
					</view>
					<view class="count" v-else>
						<text class="del" v-if="item.type==3">-{{item.price}}</text>
						<text v-else class="add">+{{item.price}}</text>
					</view>
				</view>
			</view>
		</view>
	</view>
	<u-popup :show="show" mode="center" @close="show = false" @open="show = true" bgColo="transparent" round="16">
		<view class="txPop">
			<view class="flex items-center justify-center">
				<view class="title">申请提现</view>
				<view class="closebox">
					<u-icon name="close" color="#666" size="22" @click="show = false"></u-icon>
				</view>
				<!-- <image class="close" :src="imgUrl+'12.png'" mode="" @click="show = false"></image> -->
			</view>
			<view class="input flex items-center">
				<view class="">提现金额</view>
				<view class="">
					<up-input placeholder="请输入金额" border="surround" v-model="balance" :customStyle="customStyle"
						type="number"></up-input>
				</view>
			</view>
			<view class="tips">提示：提现金额不大于200</view>
			<view class="tips2">提现至：</view>

			<view v-for="(item,index) in payList" :key="index" class="payList">
				<view class="flex items-center justify-between">
					<view class="paylist-left flex items-center">
						<image :src="imgUrl+item.img" mode=""></image>
						<view class="">{{item.title}}</view>
					</view>
					<view class="paylist-right" @click="current = item.id">
						<image :src="`${imgUrl}32.png`" mode="" v-if="item.id==current"></image>
						<image :src="`${imgUrl}33.png`" mode="" v-else>
						</image>
					</view>
				</view>
			</view>
			<view class="flex justify-center mg24">
				<view class="btn" @click="Withdrawal()">确定</view>
			</view>
		</view>
	</u-popup>
	<u-popup :show="show2" mode="center" @close="show2 = false" @open="show2 = true" bgColo="transparent" round="16">
		<view class="txPop">
			<view class="flex items-center justify-center">
				<view class="title">申请充值</view>
				<view class="closebox">
					<u-icon name="close" color="#666" size="22" @click="show2 = false"></u-icon>
				</view>
				<!-- <image class="close" :src="imgUrl+'12.png'" mode="" @click="show = false"></image> -->
			</view>
			<view class="input flex items-center">
				<view class="">充值金额</view>
				<view class="">
					<up-input placeholder="请输入金额" border="surround" v-model="balance" :customStyle="customStyle"
						type="number"></up-input>
				</view>
			</view>
			<view class="tips">提示：充值金额需要大于200</view>
			<view class="tips2">充值方式：</view>

			<view v-for="(item,index) in payList" :key="index" class="payList">
				<view class="flex items-center justify-between">
					<view class="paylist-left flex items-center">
						<image :src="imgUrl+item.img" mode=""></image>
						<view class="">{{item.title}}</view>
					</view>
					<view class="paylist-right" @click="current = item.id">
						<image :src="`${imgUrl}32.png`" mode="" v-if="item.id==current"></image>
						<image :src="`${imgUrl}33.png`" mode="" v-else>
						</image>
					</view>
				</view>
			</view>
			<view class="flex justify-center mg24">
				<view class="btn" @click="Recharge()">确定</view>
			</view>
		</view>
	</u-popup>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				titleStyle: {
					"fontSize": "34rpx",
					"fontFamily": "PingFang SC, PingFang SC-Medium",
					"fontWeight": "500",
					"color": "#ffffff"
				},
				list: [],
				show: false,
				show2: false,
				customStyle: {
					"height": "34rpx",
				},
				payList: [{
						id: 1,
						title: '微信钱包',
						img: '31.png'
					},
					// {
					// 	id: 2,
					// 	title: '银行卡',
					// 	img: '34.png'
					// },
				],
				current: 1,
				info: {},
				balance: '',
				type: uni.getStorageSync('type')
			};
		},
		onShow() {
			this.getList()
		},
		methods: {
			goback() {
				uni.navigateBack()
			},
			getList() {
				this.$http(this.$api.business.getUserPurse).then(res => {
					this.info = res.data
					if (res.data.commissionList) {
						this.list = res.data.commissionList
					} else {
						this.list = []
					}

				})
			},
			Withdrawal() {
				if (this.balance > this.info.balance) {
					this.$toast('提现金额大于可提现金额')
					return
				}

				if (this.balance <= 0 || this.balance == "") {
					this.$toast('提现金额不能为0')
					return
				}
				
				this.$http(this.$api.business.withdrawals, {
					balance: this.balance
				}).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						this.balance = ''
						return
					}
					this.$toast('提现申请成功，请等待审核')
					this.show = false
					this.balance = ''
					this.getList()
				})
			},
			Recharge() {
				let that = this
				if (this.balance < 200) {
					this.$toast('最低充值金额200元')
					return
				}
				if (this.balance <= 0 || this.balance == "") {
					this.$toast('充值金额不能为0')
					return
				}
				uni.showLoading({
					mask:true,
					title:'充值中'
				})
				this.$http(this.$api.business.recharge, {
					balance: this.balance
				}).then(res => {
					uni.hideLoading()
					if (res.code !== 200) {
						this.$toast(res.msg)
						this.balance = ''
						return
					}
					let data = res.data
					uni.requestPayment({
						provider: data.provider, //固定
						timeStamp: data.timeStamp,
						nonceStr: data.nonceStr,
						package: data.packageVal,
						signType: data.signType,
						paySign: data.paySign,
						success: function(response) {
							console.log('success:' + JSON.stringify(response));
							that.$toast('充值申请成功，请等待到账')
							that.show2 = false
							that.balance = ''
							that.getList()
						},
						fail: function(err) {
							console.log('fail:' + JSON.stringify(err));
							this.balance = ''
							if (err.errMsg == "requestPayment:fail cancel") {
								that.$toast('支付已取消')
							} else {
								that.$toast(err.errMsg)
							}

						}
					});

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
	.headerbg {
		height: 700rpx;
		width: 100%;
	}

	.contain {
		margin: 98rpx 24rpx 40rpx;

		.text1 {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #ffffff;
			margin-bottom: 16rpx;
		}

		.text2 {
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #ffffff;

			text:nth-child(1) {
				font-size: 26rpx;
			}

			text:nth-child(2) {
				font-size: 50rpx;
			}
		}

		.btn {
			width: 198rpx;
			height: 68rpx;
			background: #ffffff;
			border-radius: 40rpx;
			font-size: 24rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			text-align: center;
			color: #eb592b;
			line-height: 68rpx;
		}
	}

	.contain2 {
		background: #ffffff;
		border-radius: 12rpx;
		box-shadow: 0rpx 8rpx 12rpx 0rpx rgba(235, 235, 235, 0.30);
		padding: 24rpx 24rpx 0;
		margin: 0 24rpx;
		box-sizing: border-box;

		.mg24 {
			margin-bottom: 28rpx;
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

		.list-item {
			height: 140rpx;
			border-top: 2rpx solid rgba(0, 0, 0, 0.10);
			padding-top: 32rpx;
			box-sizing: border-box;

			.list-item-left {
				text:nth-child(1) {
					font-size: 28rpx;
					font-family: PingFang SC, PingFang SC-Bold;
					font-weight: 700;
					color: #333333;
				}

				text:nth-child(2) {
					font-size: 24rpx;
					font-family: PingFang SC, PingFang SC-Regular;
					font-weight: 400;
					color: #999999;
					margin-top: 12rpx;
				}
			}

			.count {
				.add {
					font-size: 36rpx;
					font-family: DIN Alternate, DIN Alternate-Bold;
					font-weight: 700;
					color: #00d028;
				}

				.del {
					font-size: 36rpx;
					font-family: DIN Alternate, DIN Alternate-Bold;
					font-weight: 700;
					color: #cc3138;
				}
			}
		}
	}

	.txPop {
		width: 578rpx;
		// height: 580rpx;
		background: linear-gradient(180deg, #ffcfbf 0%, #ffffff 25%);
		border-radius: 16rpx;
		padding: 40rpx 52rpx 0;
		box-sizing: border-box;
		position: relative;

		.mg24 {
			margin-top: 44rpx;
		}

		.btn {
			width: 308rpx;
			height: 82rpx;
			background: linear-gradient(270deg, #eb592b, #f09072);
			border-radius: 42rpx;
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #ffffff;
			line-height: 82rpx;
		}

		.title {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
		}

		.closebox {
			position: absolute;
			right: 24rpx;
			top: 24rpx;
			width: 50rpx;
			height: 50rpx;
			// margin-right: 40rpx;
			margin-left: 140rpx;
		}

		.input {
			margin-top: 54rpx;
			margin-top: 24rpx;

			view:nth-child(1) {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #333333;
				margin-right: 32rpx;
			}

			view:nth-child(2) {
				width: 322rpx;
				height: 58rpx;
			}
		}

		.tips {
			font-size: 24rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #999999;
			margin-top: 24rpx;
			margin-bottom: 24rpx;
		}

		.tip2 {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
			margin-bottom: 16rpx;
		}

		.payList {
			margin: 16rpx 0 0;
		}

		.paylist-left {
			font-size: 24rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #666666;

			image {
				width: 42rpx;
				height: 42rpx;
				margin-right: 4rpx;
			}
		}

		.paylist-right {
			image {
				width: 34rpx;
				height: 34rpx;
			}
		}
	}
</style>