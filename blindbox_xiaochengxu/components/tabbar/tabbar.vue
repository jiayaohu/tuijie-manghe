<template>
	<view class="contain">
		<view class="flex items-center justify-between tabcontain">
			<view v-for="(item, index) in list" :key="index" @click="handleTabClick(item, index)"
				style="flex:1;min-height: 100%;display: flex;align-items: center;justify-content: center;">
				<view class="flex items-center flex-col">
					<image :src="current == index ? item.selectedIconPath : item.iconPath" mode=""></image>
					<view class="defaultText" :class="{ 'selectText': current == index }">
						{{ item.text }}
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			current: {
				type: Number,
				default: 0
			},

		},
		created() {
			this.type_user = uni.getStorageSync('type') ? uni.getStorageSync('type') : 0
			this.list = this['list' + this.type_user]
			console.log(this.list, 'this.list');
		},
		data() {
			return {
				type_user: 1,
				list: [],
				list0: [{
						text: "首页",
						pagePath: "/user/index/index",
						iconPath: "/static/images/tab/userindex.png",
						selectedIconPath: "/static/images/tab/userindex1.png",
						type: 1,
					},
					{
						text: "盲盒",
						pagePath: "/user/box/box",
						iconPath: "/static/images/tab/userbox.png",
						selectedIconPath: "/static/images/tab/userbox1.png",
						type: 1,
					},
					{
						text: "卡券",
						pagePath: "/user/coupon/coupon",
						iconPath: "/static/images/tab/usercoupon.png",
						selectedIconPath: "/static/images/tab/usercoupon1.png",
						type: 1,
					},
					{
						text: "我的",
						pagePath: "/user/my/my",
						iconPath: "/static/images/tab/usermy.png",
						selectedIconPath: "/static/images/tab/usermy1.png",
						type: 1,
					}
				],
				list2: [{
						text: "商家",
						pagePath: "/salesman/business/business",
						iconPath: "/static/images/tab/shop.png",
						selectedIconPath: "/static/images/tab/shop1.png",
						type: 2,
					},
					{
						text: "统计",
						pagePath: "/salesman/statistics/statistics",
						iconPath: "/static/images/tab/statistics.png",
						selectedIconPath: "/static/images/tab/statistics1.png",
						type: 2,
					},
					{
						text: "我的",
						pagePath: "/user/my/my",
						iconPath: "/static/images/tab/usermy.png",
						selectedIconPath: "/static/images/tab/usermy1.png",
						type: 2,
					}
				],
				list1: [{
						text: "卡券",
						pagePath: "/business/coupon/coupon",
						iconPath: "/static/images/tab/usercoupon.png",
						selectedIconPath: "/static/images/tab/usercoupon1.png",
						type: 2,
					},
					{
						text: "盲盒",
						pagePath: "/business/box/box",
						iconPath: "/static/images/tab/userbox.png",
						selectedIconPath: "/static/images/tab/userbox1.png",
						type: 2,
					},
					{
						text: "我的",
						pagePath: "/user/my/my",
						iconPath: "/static/images/tab/usermy.png",
						selectedIconPath: "/static/images/tab/usermy1.png",
						type: 2,
					}
				]
			};
		},
		methods: {
			handleTabClick(item, index) {
				console.log(item.pagePath);
				this.$nav(`${item.pagePath}`, 4)
			},
			changetab() {
				console.log('123123');
				this.type_user = uni.getStorageSync('type') ? uni.getStorageSync('type') : 0
				this.list = this['list' + this.type_user]
			},
		}
	}
</script>

<style lang="scss">
	.contain {
		position: fixed;
		bottom: 0rpx;
		left: 0rpx;
	}

	.tabcontain {
		width: 100vw;
		height: 160rpx;
		background: #ffffff;
		border-radius: 60rpx 60rpx 0rpx 0rpx;
		box-shadow: 0rpx -4rpx 14rpx 0rpx rgba(131, 131, 131, 0.10);
		box-sizing: border-box;

		image {
			width: 48rpx;
			height: 48rpx;
		}

		.defaultText {
			font-size: 20rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #333333;
		}

		.selectText {
			font-size: 20rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #ed581d;
		}
	}
</style>