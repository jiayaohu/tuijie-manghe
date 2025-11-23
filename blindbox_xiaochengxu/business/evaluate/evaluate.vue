<template>
	<navbar back :title="'评价'" @onBack="goBack"></navbar>
	<view class="contain">
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">总分：{{ scoreSum }}分</view>
		</view>
		<view class="flex items-center justify-between box1">
			<view class="flex"><span style="color: #999999;width:100rpx;
	font-size: 28rpx;">服务</span><u-rate :size="'44rpx'" :count="count" v-model="source1.fwScore" readonly
					allowHalf></u-rate></view>
			<view class="status-text">
				{{ (source1.fwScore > 4) ? '非常满意' : ((source1.fwScore > 3) && (source1.fwScore <= 4)) ? '满意' :
					((source1.fwScore > 2) && (source1.fwScore <= 3)) ? '一般' : ((source1.fwScore > 1) && (source1.fwScore <=
						2)) ? '不满意' : '差评' }} </view>
			</view>
			<view class="flex items-center justify-between box1">
				<view class="flex"><span style="color: #999999;width:100rpx;
	font-size: 28rpx;">环境</span><u-rate :size="'44rpx'" :count="count" v-model="source1.hjScore" readonly
						allowHalf></u-rate></view>
				<view class="status-text">
					{{ (source1.hjScore > 4) ? '非常满意' : ((source1.hjScore > 3) && (source1.hjScore <= 4)) ? '满意' :
						((source1.hjScore > 2) && (source1.hjScore <= 3)) ? '一般' : ((source1.hjScore > 1) && (source1.hjScore
							<= 2)) ? '不满意' : '差评' }} </view>
				</view>
				<view class="flex items-center justify-between box1">
					<view class="flex"><span style="color: #999999;width:100rpx;
	font-size: 28rpx;">一致性</span><u-rate :size="'44rpx'" :count="count" v-model="source1.yzxScore" readonly
							allowHalf></u-rate></view>
					<view class="status-text">
						{{ (source1.yzxScore > 4) ? '非常满意' : ((source1.yzxScore > 3) && (source1.yzxScore <= 4)) ? '满意' :
							((source1.yzxScore > 2) && (source1.yzxScore <= 3)) ? '一般' : ((source1.yzxScore > 1) &&
								(source1.yzxScore <= 2)) ? '不满意' : '差评' }} </view>
					</view>
					<view class="mg24 flex items-center" style="margin-bottom: 24rpx;">
						<image class="line" :src="imgUrl + '18.png'" mode=""></image>
						<view class="line-text">评价</view>
					</view>

					<view v-for="(item, index) in list" :key="index">
						<view class="flex justify-between">
							<view class="flex flex-col">
								<view class="flex"><span
										style="color: #999999;width:100rpx;font-size: 28rpx;">服务</span><u-rate
										:size="'44rpx'" :count="count" v-model="item.fwScore" readonly allowHalf></u-rate>
								</view>
							</view>
							<view class="status-text">
								{{ (item.fwScore > 4) ? '非常满意' : ((item.fwScore > 3) && (item.fwScore <= 4)) ? '满意' :
									((item.fwScore > 2) && (item.fwScore <= 3)) ? '一般' : ((item.fwScore > 1) && (item.fwScore
										<= 2)) ? '不满意' : '差评' }} </view>
											<!-- <view class="status-text" v-if="item.score==4">满意</view> -->
											<!-- <view class="status-text" v-if="item.score<4">不满意</view> -->
							</view>
							<view class="contain-line" v-if="list.length - 1 !== index"></view>
							<view class="flex justify-between">
								<view class="flex flex-col">
									<view class="flex"><span
											style="color: #999999;width:100rpx;font-size: 28rpx;">环境</span><u-rate
											:size="'44rpx'" :count="count" v-model="item.hjScore" readonly
											allowHalf></u-rate>
									</view>
								</view>
								<view class="status-text">
									{{ (item.hjScore > 4) ? '非常满意' : ((item.hjScore > 3) && (item.hjScore <= 4)) ? '满意' :
										((item.hjScore > 2) && (item.hjScore <= 3)) ? '一般' : ((item.hjScore > 1) &&
											(item.hjScore
												<= 2)) ? '不满意' : '差评' }} </view>
												<!-- <view class="status-text" v-if="item.score==4">满意</view> -->
												<!-- <view class="status-text" v-if="item.score<4">不满意</view> -->
								</view>
								<view class="contain-line" v-if="list.length - 1 !== index"></view>
								<view class="flex justify-between">
									<view class="flex flex-col">
										<view class="flex"><span
												style="color: #999999;width:100rpx;font-size: 28rpx;">一致性</span><u-rate
												:size="'44rpx'" :count="count" v-model="item.yzxScore" readonly
												allowHalf></u-rate>
										</view>
									</view>
									<view class="status-text">
										{{ (item.yzxScore > 4) ? '非常满意' : ((item.yzxScore > 3) && (item.yzxScore <= 4)) ? '满意'
											: ((item.yzxScore > 2) && (item.yzxScore <= 3)) ? '一般' : ((item.yzxScore > 1) &&
												(item.yzxScore
													<= 2)) ? '不满意' : '差评' }} </view>
													<!-- <view class="status-text" v-if="item.score==4">满意</view> -->
													<!-- <view class="status-text" v-if="item.score<4">不满意</view> -->
									</view>
									<view class="contain-line" v-if="list.length - 1 !== index"></view>
									<view class="time">{{ item.exchangeTime }}</view>

								</view>



							</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			count: 5,
			list: [],
			pageNum: 1,
			pageSize: 10,
			source1: 0,
			scoreSum: 0,
		};
	},
	onShow() {
		this.$http(this.$api.user.userDetail, {}).then(res1 => {
			this.info = {
				...this.info,
				id: res1.data.releId,
				releId: res1.data.releId,
			}
			this.getList(res1.data.releId)
		})
	},
	methods: {
		goBack() {
			uni.navigateBack({
				delta: 1
			})
		},
		getList(id) {
			uni.showLoading({
				mask: true,
				title: '加载中'
			})
			this.$http(this.$api.business.getComment, {
				id: id,
				pageNum: this.pageNum,
				pageSize: this.pageSize,
			}).then(res => {
				uni.hideLoading()
				if (res.code != 200) {
					this.$toast(res.msg)
					return
				}
				this.source1 = res.data.score
				this.scoreSum=res.data.scoreSum
				if (res.data.list) {
					let arr = []
					if (this.pageNum != 1) {

						this.list = [...this.list, ...res.data.list]
					} else {
						this.list = [...res.data.list]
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
		// margin-bottom: 30rpx;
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
		margin: 24rpx 0;
	}

	.status-text {
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #999999;
	}

	.time {
		font-size: 24rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #999999;
		margin-top: 12rpx;
		text-align: right;
	}

}

.box1 {
	margin: 26rpx 0 30rpx;
}
</style>