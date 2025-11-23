<template>
	<view :style="`background: url(${imgUrl}23.png);background-size: 100% 100%;
		background-repeat: no-repeat;`" class='headerbg'>
		<u-navbar title="统计" placeholder bgColor="transparent" leftIcon=" " :titleStyle="titleStyle" :fixed="false">
		</u-navbar>
		<view style="height: 37rpx;"></view>
		<view class="time-box flex items-center justify-between" @click="show = true">
			<view class="" v-if="start&&endTime">{{start}} - {{endTime}}</view>
			<view class="" v-else>请选择时间</view>
			<image :src="imgUrl+'17.png'" mode=""></image>
		</view>
		<view class="contain">
			<view class="item flex items-center justify-between">
				<text>开通商家</text>
				<text>{{detail.busCount||0}}</text>
			</view>
			<view class="item flex items-center justify-between">
				<text>盲盒已开</text>
				<text>{{detail.boxSentNumSum||0}}</text>
			</view>
			<view class="item flex items-center justify-between">
				<text>盲盒已兑</text>
				<text>{{detail.boxReturnNumSum||0}}</text>
			</view>
			<view class="item flex items-center justify-between">
				<text>卡券已售</text>
				<text>{{detail.cardSentNumSum||0}}</text>
			</view>
			<view class="item flex items-center justify-between" style="margin-bottom: 0;">
				<text>卡券已兑</text>
				<text>{{detail.cardReturnNumSum||0}}</text>
			</view>
		</view>
	</view>
	<timeRang @show="(val)=>show=val" :show="show" @change="change"></timeRang>
	<tabbar :current="1" />
</template>

<script>
	// import tabbar from '/salesman/components/tabbar/tabbar.vue'
	import timeRang from '/components/time-rang/time-rang.vue'
	export default {
		components: {
			// tabbar
			timeRang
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
				show: false,
				start: '',
				endTime: '',
				detail: null
			};
		},
		onShow() {
			this.getList()
		},
		methods: {
			change(start, end) {
				this.start = start;
				this.endTime = end;
				this.show = false;
				this.getList()
			},
			getList() {
				let dateTime = this.start == "" || this.endTime == "" ? '' : this.start + '-' + this.endTime
				this.$http(this.$api.business.salesman, {
					dateTime
				}).then(res => {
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
		background: #fef8f2;
	}
</style>
<style lang="scss" scoped>
	.headerbg {
		min-height: 760rpx;
	}

	.time-box {
		margin: 0 24rpx;
		padding: 0 24rpx;
		box-sizing: border-box;
		height: 90rpx;
		background: #ffffff;
		border-radius: 12rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #999999;

		image {
			width: 42rpx;
			height: 42rpx;
		}
	}

	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx 24rpx;
		padding: 24rpx 64rpx;
		box-sizing: border-box;

		.item {
			margin-bottom: 38rpx;

			text:nth-child(1) {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Bold;
				font-weight: 700;
				color: #333333;
			}

			text:nth-child(2) {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Bold;
				font-weight: 700;
				color: #333333;
			}
		}
	}
</style>