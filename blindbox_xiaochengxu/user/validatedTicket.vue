<template>
	<navbar back :title="'已验券'" @onBack="goBack"></navbar>
	<view class="headerContain">
		<view class="flex justify-between">
			<view class="tablist" v-for="(item, index) in tablist" :key="index" @click="changetab(item)">
				<view class="flex flex-col items-center">
					<view class="">{{ item.title }}</view>
					<image v-if="item.id == currentTab" :src="imgUrl + '22.png'" mode=""></image>
				</view>
			</view>
		</view>
	</view>
	<view class="time" @click="show=true">
		<view>{{time}}</view>
		<image :src="imgUrl + '17.png'" mode="" />
	</view>
	<timeRang @show="(val) => show = val" :show="show" @change="change"></timeRang>
	<view class="margin24">
		<view v-for="(item, index) in list" :key="index" @click="onGo(item)">
			<view class="list_item flex">
				<view class="list_item_left flex">
					<view>{{item.commodityName?item.commodityName:item.businessName}}</view>
					<view>{{item.exchangeTime}}</view>
				</view>
				<view class="list_item_right" v-if="currentTab==1">
					¥{{item.price||0}}
				</view>
			</view>
		</view>
	</view>
	<view class="h180"></view>
</template>

<script>
	import timeRang from '/components/time-rang/time-rang.vue'
	export default {
		components: {
			// tabbar
			timeRang
		},
		data() {
			return {
				imgUrl: this.$imgUrl,
				tablist: [{
					id: 1,
					title: '卡券'
				}, {
					id: 0,
					title: '盲盒'
				}],
				currentTab: 1,
				show: false,
				list: [],
				time: '年月日至年月日',
				start: '',
				endTime: '',
				pageNum: 1,
				pageSize: 10
			};
		},
		onShow() {
			this.getDetail()

		},
		onReachBottom() {
			this.lower()
		},
		methods: {
			getDetail() {
				this.$http(this.$api.user.userDetail, {}).then(res1 => {
					this.getList(res1.data.releId)
				})
			},
			changetab(item) {
				this.currentTab = item.id
				this.pageNum = 1
				this.list = []
				this.time = '年月日至年月日'
				this.getDetail()
			},
			change(start, end) {
				this.start = start;
				this.endTime = end;
				this.time = start + '-' + end
				console.log(this.time, 'this.time');
				this.pageNum = 1
				this.list = []
				this.getDetail()
				this.show = false;
			},
			onGo(item) {
				// 1未使用详情 2已使用详情
				// if (this.currentTab == 1) {
				//     this.$nav(`/user/boxdetail/boxdetail`)

				// } else {
				//     this.$nav(`/user/boxUseDetail/boxUseDetail`)
				// }
			},
			goBack() {
				uni.navigateBack({
					delta: 1
				})
			},
			lower() {
				this.pageNum++
				this.getList()
			},
			getList(id) {
				let dateTime = this.time == '年月日至年月日' ? '' : this.time
				this.$http(this.$api.business.finishList, {
					pageNum: this.pageNum,
					pageSize: this.pageSize,
					type: this.currentTab,
					releId: id,
					dateTime
				}).then(res => {
					if (res.code != 200) {
						this.$toast(res.msg)
						return
					}
					if (res.data.rows) {
						if (this.pageNum != 1) {

							this.list = [...this.list, ...res.data.rows]
						} else {
							this.list = [...res.data.rows]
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
	.h180 {
		height: 190rpx;
	}

	.headerContain {
		height: 122rpx;
		background: #f09072;
		padding-top: 14rpx;
		padding-left: 208rpx;
		padding-right: 208rpx;
		box-sizing: border-box;
	}

	.tablist {
		font-size: 32rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #ffffff;

		image {
			width: 40rpx;
			height: 40rpx;
		}
	}

	.margin24 {
		margin: 0 24rpx;
		background: #ffffff;
		border-radius: 12rpx;
		margin-top: 24rpx;
		box-shadow: 0rpx 8rpx 12rpx 0rpx rgba(235, 235, 235, 0.30);
	}

	.time {
		background: #ffffff;
		border-radius: 12rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 24rpx;
		margin: 24rpx;
		z-index: 100;

		image {
			width: 42rpx;
			height: 42rpx;
		}

		font-size: 30rpx;
		font-family: PingFang SC,
		PingFang SC-Regular;
		font-weight: 400;
		color: #999999;
	}

	.list_item {
		align-items: center;
		justify-content: space-between;
		padding: 24rpx;
		border-bottom: 2rpx solid #f2f2f2;

		.list_item_left {
			height: 100%;
			flex-direction: column;
			justify-content: space-between;

		}
	}
</style>