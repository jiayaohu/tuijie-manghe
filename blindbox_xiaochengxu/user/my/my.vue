<template>
	<view class="navbar flex items-center">
		<view class="navbar_center" v-if="type == 0">个人中心</view>
		<view class="navbar_center" v-if="type == 1">商家中心</view>
		<view class="navbar_center" v-if="type == 2">业务中心</view>
	</view>

	<view :style="`background: url(${imgUrl}23.png);background-size: 100% 100%;

		background-repeat: no-repeat;`" class="headerbg" v-if="type == 0 && userinfor">
		<view class="flex items-center justify-between userStyle">
			<view class="flex items-center" v-if="userinfor">
				<image :src="$imgRoute + userinfor.avatar" mode=""></image>

				<view class="name">{{ userinfor.userName }}</view>
			</view>

			<view class="btn" v-if="userinfor && (userinfor.userType != 0)" @click="user_show">切换角色</view>
			<!-- <view>
				<view>用户</view>
				<view>商家</view>
				<view>业务员</view>
			</view> -->
		</view>
	</view>
	<view :style="`background: url(${imgUrl}49.png);background-size: 100% 100%;
	
		background-repeat: no-repeat;`" class="headerbg" v-if="type == 1 && userinfor">
		<view class="flex items-center justify-between userStyle">
			<view class="flex items-center">
				<image :src="$imgRoute + userinfor.avatar" mode=""></image>
				<view class="flex flex-col">
					<view class="flex items-center" v-if="userinfor" style="margin-bottom: 10rpx;">
						<view class="name">商家-{{ userinfor.userName }}</view>
					</view>
					<view class="flex items-center">
						<image :src="$imgUrl + '50.png'" mode="" style="width: 40rpx;
height: 40rpx;margin-right: 8rpx;"></image>
						<view style="font-size: 24rpx;font-family: PingFang SC, PingFang SC-Regular;font-weight: 400;
color: #267bed;">商家端</view>
					</view>
				</view>

			</view>


			<view class="btn2" v-if="userinfor && (userinfor.userType != 0)" @click="user_show">切换角色</view>
		</view>
	</view>

	<view :style="`background: url(${imgUrl}52.png);background-size: 100% 100%;
		
			background-repeat: no-repeat;`" class="headerbg" v-if="type == 2 && userinfor">
		<view class="flex items-center justify-between userStyle">
			<view class="flex items-center">
				<image :src="$imgRoute + userinfor.avatar" mode=""></image>
				<view class="flex flex-col">
					<view class="flex items-center" v-if="userinfor" style="margin-bottom: 10rpx;">
						<view class="name">业务-{{ userinfor.userName }}</view>
					</view>
					<view class="flex items-center">
						<image :src="$imgUrl + '51.png'" mode="" style="width: 40rpx;
	height: 40rpx;margin-right: 8rpx;"></image>
						<view style="font-size: 24rpx;font-family: PingFang SC, PingFang SC-Regular;font-weight: 400;
	color: #FD8023;">业务端</view>
					</view>
				</view>

			</view>


			<view class="btn3" v-if="userinfor && (userinfor.userType != 0)" @click="user_show">切换角色</view>
		</view>
	</view>
	<view class="sybox flex" v-if="type==1||type==2">
		<view class="list" v-if="type==2">
			<view>商户</view>
			<view>{{userinfor.brokerEarnings.buscount||0}}</view>
		</view>
		<view class="xian" v-if="type==2"></view>
		<view class="list">
			<view>收益</view>
			<view>¥{{userinfor.brokerEarnings.sumPrice||0}}</view>
		</view>
		<view class="xian"></view>
		<view class="list">
			<view>盲盒</view>
			<view>{{userinfor.brokerEarnings.mhPrice||0}}</view>
		</view>
		<view class="xian"></view>
		<view class="list">
			<view>卡券</view>
			<view>{{userinfor.brokerEarnings.kqPrice||0}}</view>
		</view>
	</view>

	<view class="contain">
		<view class="contain_box" v-for="(item, index) in list1" :key="index" @click="jump(item.url)">
			<view class="list-item flex items-center justify-between" v-if="indexof(item.type)">

				<view class="list-item-left flex items-center">
					<image :src="imgUrl + item.img" mode=""></image>

					<view class="">{{ item.tit }}</view>
				</view>

				<image class="list-item-right" :src="imgUrl + '17.png'" mode=""></image>
			</view>
			<view class="line" v-if="list1.length - 1 !== index"></view>
		</view>
	</view>
	<tabbar ref="tab" :current="type == 0 ? 3 : 2" />
	<phone :phone="showphone" @phone1="phoneshow" />
</template>
<script>
// import tabbar from '/user/components/tabbar/tabbar.vue'
export default {
	components: {
		// tabbar
	},
	data() {
		return {
			showphone: false,
			type: 0,
			imgUrl: this.$imgUrl,
			userinfor: null,
			list1: [],
			list: [{
				tit: "收益",
				img: "24.png",
				type: "02", //控制显示隐藏的属性
				url: "/user/myprofit/myprofit",
			},
			{
				tit: "个人资料",
				img: "25.png",
				type: "02",
				url: "/user/Personaldata",
			},
			{
				tit: "收藏",

				img: "26.png",

				type: "0",

				url: "/user/Collect",
			},{
				tit: "我的礼物",

				img: "lw.png",

				type: "0",

				url: "/user/mygift",
			},{
				tit: "地址管理",

				img: "dz.png",

				type: "0",

				url: "/user/myaddress",
			},

			{
				tit: "邀请记录",

				img: "27.png",

				type: "0",

				url: "/user/invitationRecord/invitationRecord",
			},

			{
				tit: "钱包",

				img: "24.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/myprofit/myprofit",
			},
			{
				tit: "商家资料",

				img: "24.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/merchantInformation",
			},
			{
				tit: "商家认证",

				img: "icon1.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/merchantCertification",
			},

			{
				tit: "账号",

				img: "44_icon.png",

				type: "12",

				url: "/salesman/accountNumber/accountNumber",
			},
			{
				tit: "邀请海报",

				img: "28.png",

				type: "02",

				url: "/user/InvitationPoster",
			},
			{
				tit: "门店海报",

				img: "28.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/InvitationPoster",
			},
			{
				tit: "已验券",

				img: "icon2.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/validatedTicket",
			},
			{
				tit: "上新",

				img: "icon3.png",

				type: "1", //控制显示隐藏的属性

				url: "/user/update",
			},
			{
				tit: "评价",

				img: "icon5.png",

				type: "1", //控制显示隐藏的属性

				url: "/business/evaluate/evaluate",
			},

			{
				tit: "设置",

				img: "29.png",

				type: "012",

				url: "/user/set/set",
			},

				// {

				// 	tit: '电子合同',

				// 	img: 'icon4.png',

				// 	type: '1',//控制显示隐藏的属性

				// 	url: '/user/InvitationPoster'

				// },
			],
			type: uni.getStorageSync('type')
		};
	},

	onShow() {
		this.inittab()

		this.type = uni.getStorageSync("type");



		// console.log(this.list1, this.list1);
	},

	methods: {
		inittab() {
			this.list1 = []
			let that = this
			this.$http(this.$api.user.userDetail, {}).then(res1 => {
				this.userinfor = res1.data
				uni.setStorageSync('userInfo', res1.data)
				that.list1 = that.list.filter((item) => {
					if (item.type.indexOf(that.type) != -1) {
						if (item.tit == '账号' && res1.data.isZh == 1) {
							return
						} else {
							return item
						}

					}
				});
			})

		},
		phoneshow(e) {
			this.showphone = e
		},
		indexof(text) {
			return text.indexOf(this.type) != -1;
		},
		user_show() {
			if (!this.$phoennumber()) {
				this.showphone = true
				return
			}
			this.$http(this.$api.yonghu.handoff, {}).then(res => {
				if (res.code != 200) {
					this.$toast(res.msg)
				} else {
					this.$toast('切换成功')
					this.inittab()
				}

				if (res.data.userType == uni.getStorageSync('type')) {
					uni.setStorageSync("type", 0);
				} else {
					uni.setStorageSync("type", res.data.userType);

				}
				this.type = uni.getStorageSync("type")
				this.list1 = this.list.filter((item) => {
					return item.type.indexOf(this.type) != -1;
				});
				console.log('this.list1', this.list1);
				uni.setStorageSync("userPerm", res.data.userPerm);
				this.type = uni.getStorageSync('type')
				this.$refs.tab.changetab()
			})

		},
		jump(url) {
			if (!this.$phoennumber()) {
				this.showphone = true
				return
			}
			console.log(url);

			this.$nav(url);
		},
	},
};
</script>

<style lang="scss" scoped>
.navbar {
	color: #fff;

	position: fixed;

	top: 100rpx;

	.navbar_center {
		font-size: 34rpx;

		font-family: PingFang SC, PingFang SC-Medium;

		font-weight: 500;

		text-align: center;

		color: #000000;

		margin-left: 308rpx;
	}
}

.headerbg {
	min-height: 562rpx;

	// width: 100%;

	// position: fixed;

	// background-size: 100% 100%;

	// z-index: -1;

	padding: 160rpx 0 0;

	box-sizing: border-box;

	.userStyle {
		margin: 0 24rpx 38rpx;

		image {
			width: 136rpx;

			height: 136rpx;

			border-radius: 50%;

			margin-right: 22rpx;
		}

		.name {
			font-size: 36rpx;

			font-family: PingFang SC, PingFang SC-Medium;

			font-weight: 500;

			color: #333333;
		}

		.btn {
			width: 198rpx;

			height: 68rpx;

			border: 1rpx solid #eb592b;

			border-radius: 35rpx;

			font-size: 24rpx;

			font-family: PingFang SC, PingFang SC-Semibold;

			font-weight: 600;

			text-align: center;

			color: #eb592b;

			line-height: 68rpx;
		}

		.btn2 {
			width: 198rpx;
			height: 68rpx;
			background: rgba(255, 255, 255, 0.40);
			border: 1rpx solid #267bed;
			border-radius: 35rpx;
			font-size: 24rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			text-align: center;
			color: #267bed;
			line-height: 68rpx;
		}

		.btn3 {
			width: 198rpx;
			height: 68rpx;
			background: rgba(255, 255, 255, 0.41);
			border: 1rpx solid #fd8023;
			border-radius: 35rpx;
			font-size: 24rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			text-align: center;
			color: #fd8023;
			line-height: 68rpx;
		}
	}
}

.sybox {
	position: relative;
	top: -235rpx;
	width: 702rpx;
	left: 50%;
	transform: translate(-50%, 0);
	background: #fff;
	height: 200rpx;
	font-size: 24rpx;
	font-family: PingFang SC, PingFang SC-Bold;
	font-weight: 700;
	text-align: center;
	color: #999999;
	border-radius: 12rpx;
	box-shadow: 12rpx 12rpx 12rpx 0rpx rgba(235, 235, 235, 0.3);
	align-items: center;

	.xian {
		width: 2rpx;
		height: 40rpx;
		background: rgba(0, 0, 0, 0.10);
	}

	.list {
		flex: 1;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;

		view:last-child {
			font-size: 36rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			text-align: center;
			color: #ed581d;
			margin-top: 36rpx;
		}

	}
}

.contain {
	background: #ffffff;

	position: relative;

	top: -205rpx;

	border-radius: 12rpx;

	box-shadow: 0rpx 8rpx 12rpx 0rpx rgba(235, 235, 235, 0.3);

	margin: 0 24rpx;

	padding: 40rpx 24rpx 40rpx;

	box-sizing: border-box;

	.list-item {
		.list-item-left {
			font-size: 30rpx;

			font-family: PingFang SC, PingFang SC-Medium;

			font-weight: 500;

			color: #333333;

			image {
				width: 42rpx;

				height: 42rpx;

				margin-right: 12rpx;
			}
		}

		.list-item-right {
			width: 42rpx;

			height: 42rpx;
		}
	}

	.line {
		height: 2rpx;

		background: rgba(0, 0, 0, 0.1);

		// background: #333;

		margin: 42rpx 16rpx 38rpx 54rpx;
	}
}
</style>