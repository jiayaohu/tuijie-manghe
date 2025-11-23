<template>
	<view class="contain">
		<view class="flex items-center justify-between tabcontain">
			<view v-for="(item, index) in list" :key="index" @click="handleTabClick(item, index)">
				<view class="flex items-center flex-col" v-if="item.type==type_user">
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
	created(){
		this.type_user=uni.getStorageSync('type')?uni.getStorageSync('type'):1
	},
	data() {
		return {
			type_user:1,
			list: [{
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
				text: "优惠券",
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
			}, {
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
				selectedIconPath: "/static/images/tab/statistics.png",
				type: 2,
			},
			{
				text: "我的",
				pagePath: "/salesman/my/my",
				iconPath: "/static/images/tab/usermy.png",
				selectedIconPath: "/static/images/tab/usermy1.png",
				type: 2,
			}, {
				text: "卡券",
				pagePath: "/business/coupon/coupon",
				iconPath: "/static/images/tab/usercoupon.png",
				selectedIconPath: "/static/images/tab/usercoupon1.png",
				type: 3,
			},
			{
				text: "盲盒",
				pagePath: "/business/box/box",
				iconPath: "/static/images/tab/userbox.png",
				selectedIconPath: "/static/images/tab/userbox1.png",
				type: 3,
			},
			{
				text: "我的",
				pagePath: "/business/my/my",
				iconPath: "/static/images/tab/usermy.png",
				selectedIconPath: "/static/images/tab/usermy1.png",
				type: 3,
			}
			]
		};
	},
	methods: {
		handleTabClick(item, index) {
			this.$nav(`${item.pagePath}`, 4)
		}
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
	padding: 0 56rpx;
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