<template>
	<videosee :video="video" :back="back"></videosee>
	<navbar back :title="'卡券'" @onBack="goBack"></navbar>
	<!-- h166 -->
	<view class="headerContain">
		<view class="mg24 flex items-center justify-between">
			<view class="once flex items-center">
				<qc-region class="box" :arr="cityarr" @region="resgclick" :color="'#fff'" />
				<image :src="imgUrl + '16.png'"></image>
			</view>
			<view class="once flex items-center">
				<picker @change="bindPickerChange" :range="array" range-key="name">
					<view class="uni-input">{{ activesq ? activesq.name : '不限商圈' }}</view>
				</picker>
				<image :src="imgUrl + '16.png'"></image>
			</view>
			<view class="once " @click="tabchange(1)" :class="isNear == '0' ? 'once_active' : ''">附近</view>
			<view class="once" @click="tabchange(2)" :class="isRanking == '0' ? 'once_active' : ''">
				排名</view>
		</view>
		<view class="tabStyle">
			<scroll-view scroll-x="true" class="scrollStyle" @scroll="scroll">
				<block v-for="(item, index) in tabList" :key="index">
					<view class="tabStyle_item" @click="changeTab(item)">
						<view class="tabStyle_item2 flex flex-col items-center"
							:class="{ 'tabStyle_item2_active': item.id == currentTab }">
							<view>{{ item.name }}</view>
						</view>

					</view>
				</block>
			</scroll-view>
		</view>
	</view>
	<view class="mg24">
		<view v-for="(item, index) in list" :key="index" @click="$nav(`/user/couponDetail/couponDetail?id=${item.id}`)">
			<view class="flex items-center list-item" v-if="item.price">
				<view style="position: relative;margin-right: 24rpx;" class="video"
				@click.stop.prevent="video = item.explainVideo?$imgRoute + item.explainVideo:''">
					<image :src="$imgRoute + (item.urlList ? item.urlList[0] : '')" mode=""></image>
					<view class="videobox" v-if="item.explainVideo">
						<image :src="imgUrl + 'bf.png'" mode="scaleToFill" /> 视频讲解
					</view>
				</view>
				<view class="">
					<view class="list-item-tit">{{ item.name }}</view>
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
	<view style="height: 24rpx;"></view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			tabList: [],
			currentTab: 1,
			list: [],
			pageNum: 1,
			pageSize: 10,
			isNear: '0',
			isRanking: '',
			cityarr: '北京市',
			cityId: '',
			array: [

			],
			arrcity: [0, 0, 0],
			activesq: null,
			video: ''


		};
	},
	onLoad(options) {
		this.inittype()
		this.cityId = uni.getStorageSync('area_id') + '000000'
		this.cityarr = uni.getStorageSync('area_name')
		this.initlistcity('', '', this.cityId)

	},
	onShareAppMessage(res) {
		if (res.from === 'button') { // 来自页面内分享按钮
			console.log(res.target)
		}
		return {
			title: '卡券',
			path: `/user/allCoupons/allCoupons?scene=${uni.getStorageSync('userInfo').id}`
		}
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initshop()
	},
	methods: {
		back() {
			this.video = ''
		},
		resgclick(ele) {
			this.pageNum = 1
			this.list = []
			let province_id = ele[0].code + '0000000000'
			let city_id = ele[1].code + '00000000'
			let area_id = ele[2].code + '000000'
			// this.arrcity = [province_id, city_id, area_id]
			this.cityId = ele[2].code + '000000'
			this.cityarr = ele[2].name
			this.initlistcity(province_id, city_id, area_id)
			this.initshop()


		},
		initlistcity(provinceId, cityId, areaId) {
			let that = this
			that.$http(that.$api.yonghu.shopList, {
				provinceId: provinceId,
				cityId: cityId,
				// areaId: areaId,
			}).then(res => {
				that.array = res.data
				that.array.unshift({
					name: '不限商圈',
					cityId: ''
				})
			})


			// console.log();
		},
		bindPickerChange(e) {
			this.pageNum = 1
			this.list = []
			this.activesq = this.array[e.detail.value]
			this.initshop()
		},
		tabchange(type) {
			if (type == 1) {
				this.isNear = '0';
				this.isRanking = '';
			} else {
				this.isNear = '';
				this.isRanking = '0';
			}
			this.pageNum = 1;
			this.list = [];

			this.initshop();


		},
		changeTab(item) {
			this.currentTab = item.id

		},
		goBack() {
			let pages = getCurrentPages();
			if (pages[pages.length - 2]) {
				//如果有上一页，就返回上一页
				uni.navigateBack({
					delta: 1
				})
			} else {
				uni.reLaunch({
					url: "/user/index/index"
				});
			}
		},
		inittype() {

			this.$http(this.$api.yonghu.typeList, {}).then(res => {
				this.tabList = res.data
				this.tabList.unshift({
					name: '全部',
					id: ''
				})
				this.currentTab = res.data[0].id
				this.initshop()
			})
		},
		changeTab(item) {
			this.list = []
			this.currentTab = item.id
			this.pageNum = 1
			this.initshop()
		},
		initshop() {
			let that = this
			uni.showLoading({
				title: '加载中',
				mask: true
			})

			wx.getLocation({
				type: 'wgs84', // 返回可以用于wx.openLocation的经纬度
				success: (respones) => {

					let obj = {
						pageNum: this.pageNum,
						pageSize: this.pageSize,
						latitude: respones.latitude,
						longitude: respones.longitude,
					}
					if (that.activesq && that.activesq.id) {
						obj['releId'] = this.activesq.id
					}
					if (that.isRanking) {
						obj['isRanking'] = that.isRanking
					}
					// if (that.cityId) {
					// 	obj['areaId'] = that.cityId
					// }
					if (that.currentTab) {
						obj['typeId'] = that.currentTab
					}
					if (that.isNear) {
						obj['isNear'] = that.isNear
					}

					that.$http(that.$api.yonghu.type_list, obj).then(res => {
						uni.hideLoading()
						if (res.data.rows.length > 0) {
							that.list = [...that.list, ...res.data.rows]
						} else {
							if (that.pageNum != 1) that.pageNum--

						}

					})

				},
				fail: (err) => {
					console.error('获取位置失败', err);
				}
			});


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
.mg24 {
	margin: 0 24rpx;
}

.headerContain {
	// height: 166rpx;
	background: #f09072;
	padding-top: 14rpx;
	box-sizing: border-box;
	padding-bottom: 24rpx;

	.once {
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #ffffff;

		image {
			width: 30rpx;
			height: 30rpx;
			margin-left: 6rpx;
		}
	}

	.once_active {
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #f09072;
		background: #fff;
		border-radius: 30rpx;
		padding: 8rpx 12rpx;
	}

	.tabStyle {
		// height: 348rpx;
		margin-left: 24rpx;
		margin-top: 30rpx;

		.scrollStyle {
			white-space: nowrap;
			width: 100%;
			// margin-top: 30rpx;
		}

		.tabStyle_item {
			// width: 320rpx;
			display: inline-block; // 图片的外层定义成行内元素才可进行滚动
			margin: 0 78rpx 0 0;

		}

		.tabStyle_item2 {
			font-size: 32rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #ffffff;
		}

		.tabStyle_item2_active {
			padding: 10rpx 34rpx;
			box-sizing: border-box;
			background: #ffffff;
			border-radius: 32rpx;
			font-size: 32rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			color: #ed581d;
		}
	}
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
		}
	}

	image {
		width: 220rpx;
		height: 220rpx;
		border-radius: 12rpx;

	}

	.list-item-tit {
		// width: 200rpx;
		width: 410rpx;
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
		}

		text:nth-child(2) {
			font-size: 40rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #cc3138;
			margin-right: 12rpx;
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
}
</style>