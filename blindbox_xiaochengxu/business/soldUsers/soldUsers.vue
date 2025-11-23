<template>
	<navbar :title="tabTitle" back @onBack="goBack"></navbar>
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
	<view class="margin24" :style="`padding-bottom:${list.length <= 0 ? '100rpx' : '0rpx'}`">
		<view v-for="(item, index) in list" :key="index">
			<view class="flex items-center justify-between list-item">
				<view class="flex items-center">
					<image :src="$imgRoute + item.userAvatar" mode=""></image>
					<view class="name">{{ item.userName }}<view class="tel">{{ item.userPhone }}</view>
					</view>
				</view>
				<view class="tel1">{{ item.busUserName }}</view>
			</view>
			<view class="line" v-if="list.length - 1 !== index"></view>

		</view>
		<view v-if="list.length <= 0">
			<u-empty mode="list" marginTop="60" text="暂无数据"></u-empty>
		</view>
	</view>
	<view class="h180"></view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			tabTitle: '',
			tablist: [{
				id: 1,
				title: '已兑'
			}, {
				id: 0,
				title: '未兑'
			}],
			currentTab: 1,
			type: 0,
			id: '',
			list: [],
			pageNum: 1,
			pageSize: 10,
			status: ''
		};
	},
	onLoad(options) {
		if (options.status == 1) {
			this.tabTitle = '已购用户' //卡券跳转
			this.type = 1
			this.status = options.currentstatus
		} else {
			this.tabTitle = '已开用户' //盲盒跳转
			this.type = 0
			this.status = options.currentstatus
		}
		this.id = options.id

	},
	onShow() {
		this.getList()
	},
	onReachBottom() {
		this.lower()
	},
	methods: {
		goBack() {
			uni.navigateBack()
		},
		lower() {
			this.pageNum++
			this.getList()
		},
		getList() {
			uni.showLoading({
				mask: true,
				title: '加载中'
			})
			this.$http(this.$api.business.commUsersUserList, {
				releId: this.id,
				type: this.type,
				status: this.currentTab,
				pageNum: this.pageNum,
				pageSize: this.pageSize,
			}).then(res => {
				uni.hideLoading()
				if (res.code != 200) {
					this.$toast(res.msg)
					return
				}
				if (res.data.rows) {
					let arr = []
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
		changetab(item) {
			this.currentTab = item.id
			this.list = []
			this.pageNum = 1
			this.getList()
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
	margin: 24rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 24rpx 0;
	box-sizing: border-box;
}

.list-item {
	padding: 0 24rpx;
	box-sizing: border-box;

	image {
		width: 82rpx;
		height: 82rpx;
		border-radius: 50%;
		margin-right: 24rpx;
	}

	.name {
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #333333;
	}

	.tel {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
	}

	.tel1 {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		text-align: right;
		color: #ed581d;
	}


}

.line {
	height: 2rpx;
	background: #f4f4f4;
	margin: 22rpx 0 26rpx 106rpx;
}
</style>