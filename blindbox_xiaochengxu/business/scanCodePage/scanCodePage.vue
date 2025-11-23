<template>
	<navbar :title="'扫一扫'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view class="h1">{{ msg == '成功' ? '核销成功' : msg }}</view>
		<image :src="$imgRoute+shopdetial.img" mode="" class="img1"></image>
		<view class="box1 flex items-center justify-between">
			<text>卡券</text>
			<text>{{shopdetial.name||''}}</text>
		</view>
		<view class="box1 flex items-center justify-between">
			<text>价格</text>
			<text>¥{{shopdetial.price||0}}</text>
		</view>
		<view class="box1 flex items-center justify-between">
			<text>到期时间</text>
			<text>{{shopdetial.expiredTime.split(' ')[0]}}</text>
		</view>
		<view class="box1 flex items-center justify-between">
			<text>购买时间</text>
			<text>{{shopdetial.lqTime}}</text>
		</view>
		<view class="box1 flex items-center justify-between" v-if="msg == '成功'">
			<text>兑换时间</text>
			<text>{{shopdetial.dhTime}}</text>
		</view>
		<view class="box1 flex items-center justify-between" style="margin-bottom: 0;">
			<text>兑换用户</text>
			<text>{{shopdetial.userName||''}}</text>
		</view>
		<view class="box1 flex items-center justify-between" style="margin-bottom: 0;">
			<text>扫码店员</text>
			<text>{{shopdetial.dhUserName||''}}</text>
		</view>
		
	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				msg: '',
				shopdetial: null
			};
		},
		onLoad(options) {
			this.msg = options.msg
			this.id = options.id
			this.init()

		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			init() {
				// exchange
				this.$http(this.$api.yonghu.exchange, {
					id: this.id
				}).then(res => {
					console.log(res);
					this.shopdetial = res.data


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
		margin: 24rpx;
		padding: 24rpx;
		box-sizing: border-box;
		background: #ffffff;
		border-radius: 12rpx;
	}

	.h1 {
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #333333;
	}

	.img1 {
		width: 100%;
		height: 366rpx;
		margin: 24rpx 0 30rpx;
	}

	.box1 {
		margin-bottom: 30rpx;
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;

		text:nth-child(1) {
			color: #999999;
		}

		text:nth-child(2) {
			color: #333333;
		}
	}
</style>