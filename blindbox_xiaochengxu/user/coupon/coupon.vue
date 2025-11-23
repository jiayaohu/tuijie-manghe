<template>
	<videosee :video="video" :back="back"></videosee>
	<navbar :title="'卡券'"></navbar>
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
	<view class="margin24">
		<view v-for="(item, index) in list" :key="index" @click="onGo(item)">
			<view class="flex items-center list-item">
				<view style="position: relative;margin-right: 24rpx;" class="video"
					@click.stop.prevent="video = item.explainVideo ? $imgRoute + item.explainVideo : ''">
					<image :src="$imgRoute + (item.coverImgList ? item.coverImgList[0] : '')" mode=""></image>
					<view class="videobox" v-if="item.explainVideo">
						<image :src="imgUrl + 'bf.png'" mode="scaleToFill" /> 视频讲解
					</view>
				</view>
				<view class="">
					<view class="list-item-tit">{{ item.commodityName }}</view>
					<view class="list-item-price">
						<text>￥</text>
						<text>{{ item.price }}</text>
						<text>￥{{ item.lineationPrice }}</text>
					</view>
					<view class="list-item-address">{{ item.businessAddress }}</view>
					<view class="btnright">
						<image :src="imgUrl + 'dw.png'" mode="scaleToFill" />
						{{ item.distance ||0}}km
					</view>
				</view>
			</view>
		</view>
		<view v-if="!list.length" style="text-align: center;margin-top: 100rpx;">暂无数据</view>
	</view>
	<view class="h180"></view>
	<tabbar :current="2" />
</template>

<script>
// import tabbar from '/user/components/tabbar/tabbar.vue'
export default {
	components: {
		// tabbar
	},
	data() {
		return {
			imgUrl: this.$imgUrl,
			tablist: [{
				id: 0,
				title: '未使用'
			}, {
				id: 1,
				title: '已使用'
			}],
			currentTab: 0,
			list: [],
			pageNum: 1,
			pageSize: 10,
			video: '',
		};
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initlist()
	},
	onLoad(options) {

	},
	onShow() {
		this.initlist()
	},
	methods: {
		back() {
			this.video = ''
		},
		changetab(item) {
			this.currentTab = item.id
			this.list = []
			this.pageNum = 1
			this.initlist()
		},
		initlist() {
			this.$http(this.$api.yonghu.commUserslist, { pageNum: this.pageNum, pageSize: this.pageSize, type: 1, status: this.currentTab ,latitude:uni.getStorageSync('latitude'),longitude:uni.getStorageSync('longitude')}).then(res => {
				if (res.data.rows.length > 0) {
					if (this.pageNum == 1) return this.list = res.data.rows
					this.list = [...this.list, ...res.data.rows]
				} else {
					this.pageNum--
				}

			})

		},
		onGo(item) {
			// 1未使用详情 2已使用详情
			if (this.currentTab == 1) {
				// this.$nav(`/user/boxdetail/boxdetail`)
				this.$nav(`/user/boxUseDetail/boxUseDetail?id=${item.id}`)
			} else {
				this.$nav(`/user/couponNotUsedetail/couponNotUsedetail?id=${item.id}`)

			}

			// this.$nav(`/user/boxUseDetail/boxUseDetail`)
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
}

.list-item {
	height: 268rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 0 24rpx;
	box-sizing: border-box;
	margin-top: 24rpx;
	position: relative;

	.videobox {
		position: absolute;
		width: 220rpx;
		height: 48rpx;
		bottom: 6rpx;
		background: rgba(0, 0, 0, 0.70);
		border-radius: 0rpx 0rpx 12rpx 12rpx;
		color: #FFF;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 22rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #ffffff;

		image {
			width: 32rpx;
			height: 32rpx;
			border-radius: 12rpx;

		}
	}

	.btnright {
		display: flex;
		align-items: center;
		position: absolute;
		right: 24rpx;
		bottom: 24rpx;

		image {
			width: 48rpx;
			height: 48rpx;
			margin-right: 14rpx;

		}

		font-size: 28rpx;
		font-family: PingFang SC,
		PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #666666;
	}

	image {
		width: 220rpx;
		height: 220rpx;
		margin-right: 12rpx;
		border-radius: 12rpx;

	}

	.list-item-tit {
		width: 200rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		margin-bottom: 24rpx;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.list-item-price {
		margin-bottom: 24rpx;

		text:nth-child(1) {
			font-size: 20rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #cc3138;
			// text-decoration: line-through;
		}

		text:nth-child(2) {
			font-size: 40rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #cc3138;
			margin-right: 12rpx;
			// text-decoration: line-through;
		}

		text:nth-child(3) {
			font-size: 26rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			text-decoration: line-through;
			color: #999999;
		}
	}

	.list-item-address {
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		width: 268rpx;
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
		overflow: hidden;
		text-overflow: ellipsis;
	}
}
</style>