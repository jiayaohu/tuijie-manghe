<template>
	<navbar back :title="'评价'" @onBack="goBack"></navbar>
	<view class="contain">
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">评价</view>
		</view>
		<view class="contain-line"></view>
		<view class="flex items-center justify-between">
			<view class="flex"><span style="width: 100rpx;">服务</span><u-rate :size="'44rpx'" :count="count" v-model="value" allowHalf></u-rate></view>
			<view class="status-text">{{ (value > 4) ? '非常满意' : ((value > 3) && (value <= 4)) ? '满意' : ((value > 2) && (value
				<= 3)) ? '一般' : ((value > 1) && (value <= 2)) ? '不满意' : '差评' }} </view>
			</view>
			<view class="flex items-center justify-between">
				<view class="flex" style="margin: 24rpx 0;"><span style="width: 100rpx;">环境</span><u-rate :size="'44rpx'" :count="count" v-model="value1" allowHalf></u-rate></view>
				<view class="status-text">{{ (value1 > 4) ? '非常满意' : ((value1 > 3) && (value1 <= 4)) ? '满意' : ((value1 > 2) &&
					(value1
						<= 3)) ? '一般' : ((value1 > 1) && (value1 <= 2)) ? '不满意' : '差评' }} </view>
				</view>
				<view class="flex items-center justify-between">
					<view class="flex"><span style="width: 100rpx;">一致性</span><u-rate :size="'44rpx'" :count="count" v-model="value2" allowHalf></u-rate></view>
					<view class="status-text">{{ (value2 > 4) ? '非常满意' : ((value2 > 3) && (value2 <= 4)) ? '满意' : ((value2 > 2)
						&& (value2
							<= 3)) ? '一般' : ((value2 > 1) && (value2 <= 2)) ? '不满意' : '差评' }} </view>
					</view>
					<view class="btn" @click="submit()">确定</view>
				</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			count: 5,
			value: 4,
			value1:4,
			value2:4,
			id: '',
		};
	},
	onLoad(options) {
		this.id = options.id
	},
	methods: {
		goBack() {
			uni.navigateBack({
				delta: 1
			})
		},
		submit() {
			// commUsers
			this.$http(this.$api.yonghu.commUsers, { id: this.id, fwScore: this.value,hjScore: this.value1,yzxScore:this.value2}).then(res => {
				if (res.code == 200) {
					this.$toast('评价成功')
					setTimeout(() => {
						uni.navigateBack({
							delta: 1
						})
					}, 1000)

				}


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
	padding: 24rpx;
	box-sizing: border-box;

	.mg24 {
		margin-bottom: 30rpx;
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

	.contain-line {
		height: 2rpx;
		background: #f5f6f7;
		margin-bottom: 30rpx;
	}

	.status-text {
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #999999;
	}

	.btn {
		height: 90rpx;
		background: linear-gradient(270deg, #eb592b, #f09072);
		border-radius: 46rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #ffffff;
		line-height: 90rpx;
		margin-top: 478rpx;
	}
}
</style>