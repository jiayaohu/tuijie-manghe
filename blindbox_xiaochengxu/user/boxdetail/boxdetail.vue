<template>
	<videosee :video="video" :back="back"></videosee>
	<view class="swiper">
		<u-swiper :list="swiperlist" keyName="image" @change="e => current = e.current" height="562rpx"
			imgMode="scaleToFill" radius="0">
		</u-swiper>
		<view class="navbar flex items-center">
			<view class="navbar_left flex items-center" @click="_back()">
				<image :src="imgUrl + '5.png'" mode=""></image>
			</view>
			<!-- <view class="navbar_center">卡券详情</view> -->
		</view>
	</view>
	<view class="box1">
		<view class="box1-top flex items-center justify-between">
			<view class="box1-top-left">
				<text>{{ shopdetail.name || '' }}</text>
				<text style="margin-left: 10rpx;">￥{{ shopdetail.lineationPrice }}</text>
				<!-- <text style="margin-left: 10rpx;">￥{{ shopdetail.price }}</text> -->
			</view>
			<view class="box1-top-right">
				{{ shopdetail.expiredTime.split(' ')[0] }}前使用
			</view>
		</view>
		<view class="line"></view>
		<view class="box1-bottom flex items-center justify-between">
			<view class="" @click.stop.prevent="$nav(`/user/store/store?title=${shopdetail.businessName}&busId=${shopdetail.busId}`)">
				<view class="tit">{{ shopdetail.businessName }}</view>
				<view class="price"> {{ shopdetail.businessAddress }}</view>
			</view>
			<button open-type="share" class="btn">转送</button>
		</view>
	</view>
	<view class="box3">
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">使用说明</view>
		</view>
		<view class="box3-text">请到门店后出示二维码给店员扫码核销</view>
		<view class="box3-code flex justify-center">
			<image :src="code" mode="" @click="lookImg(code)"></image>
		</view>
		<view>
			<image v-for="item, index in detailImgList" :src="item" mode="" />
		</view>
		<text style="font-size: 26rpx;color:#666;">{{ shopdetail.content }}</text>
	</view>
	<view class="status-text">{{ shopdetail.businessName }} 在售卡券（{{ total }}）</view>
	<view v-for="(item, index) in list" :key="index" @click="$nav( `/user/couponDetail/couponDetail?id=${item.id}` )">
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
						{{ item.distance||0 }}km
					</view>
				</view>
			</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			shopdetail: null,
			swiperlist: [],
			detailImgList: [],
			list: [],
			contnet: 0,
			total: 0,
			pageNum: 1,
			pageSize: 10,
			code: '',
			video:'',
		};
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initshoplist()
	},
	onLoad(options) {
		this.id = options.id
		this.shopinit()
		wx.getLocation({
				type: 'wgs84', // 返回可以用于wx.openLocation的经纬度
				success: (res) => {
			
					uni.setStorageSync('latitude', res.latitude)
					uni.setStorageSync('longitude', res.longitude)
				},
				fail: (err) => {
					console.error('获取位置失败', err);
				}
			});

	},
	onShareAppMessage: function (ops) {
		//转发事件来源。
		//button：页面内转发按钮；
		//menu：右上角转发菜单
		if (ops.from === 'button') {
			var title = ops.target.dataset.title;
		
		};
		let time= new Date().getTime()
		this.$http(this.$api.yonghu.transfer, { id: this.id, userId:uni.getStorageSync('userInfo').id, randomStr:time}).then(res => {
				this.total = res.data.total
				if (res.data.rows.length > 0) {
					this.list = [...this.list, ...res.data.rows]
				} else {
					this.pageNum--
				}

			})

		return {
			title: `${uni.getStorageSync('userInfo').userName}赠送的一个盲盒`, //转发的标题。当前小程序名称
			path: `user/index/index?id=${this.shopdetail.id}&userId=${uni.getStorageSync('userInfo').id}&username=${uni.getStorageSync('userInfo').userName}&time=${time}&cardIfoid=${this.id}`, //转发的路径
			imageUrl: this.swiperlist[0].image,//自定义图片路径 支持PNG及JPG。显示图片长宽比是 
		}
	},
	methods: {
		back(){
			this.video = ''
		},
		_back() {
			uni.navigateBack()
		},
		// zhuanzeng() {
		// 	// api/commUsers/transfer
		// 	this.$http(this.$api.yonghu.transfer, { id: this.id }).then(res => {

		// 	})

		// },
		lookImg(code) {
			uni.previewImage({
				urls: [code], // 图片列表
				current: 0, // 当前显示图片的索引
				indicator: 'default' // 图片指示器样式，默认为圆点
			})
		},
		initshoplist() {
			this.$http(this.$api.yonghu.type_list, { busId: this.shopdetail.busId, pageNum: this.pageNum, pageSize: this.pageSize,latitude: uni.getStorageSync('latitude'),
				longitude: uni.getStorageSync('longitude') }).then(res => {
				this.total = res.data.total
				if (res.data.rows.length > 0) {
					this.list = [...this.list, ...res.data.rows]
				} else {
					this.pageNum--
				}

			})

		},
		getcode() {
			uni.request({
				url: this.$rootUrl + '/api/commodity/getCode/' + this.id,
				header: {
					"Authorization": 'Bearer ' + uni.getStorageSync('token')
				},
				responseType: 'arraybuffer',
				success: (res) => {
					this.code = "data:image/png;base64," + uni.arrayBufferToBase64(res.data)
				}
			});

		},
		shopinit() {
			let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.commodity1))
			objbox.url = objbox.url + `/${this.id}`
			this.$http(objbox, {}).then(res => {
				this.shopdetail = res.data
				this.getcode()
				this.swiperlist = res.data.coverImgList.map(item => { return { image: this.$imgRoute + item } })
				this.detailImgList = res.data.detailImgList.map(item => { return this.$imgRoute + item })
				console.log(this.swiperlist);
				this.initshoplist()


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
.swiper {
	// margin: 0 24rpx 30rpx;
	// width: 100%;
	height: 562rpx;
	position: relative;


	::v-deep .u-swiper {
		height: 562rpx !important;
	}

	.navbar {
		color: #fff;
		position: fixed;
		top: 100rpx;

		.navbar_center {
			font-size: 34rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #ffffff;
			margin-left: 236rpx;
		}

		.navbar_left {
			font-size: 28rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #2f3334;
			margin-left: 24rpx;

			image {
				width: 40rpx;
				height: 40rpx;
			}

			view {
				margin-right: 6rpx;
			}
		}
	}

}

.box1 {
	// height: 170rpx;
	background: #ffffff;
	border-radius: 12rpx;
	margin: 18rpx 24rpx 24rpx;
	padding: 0 24rpx;
	box-sizing: border-box;

	.box1-top {
		padding: 24rpx 0;
		box-sizing: border-box;

		.box1-top-left {
			text:nth-child(1) {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #333333;
			}

			text:nth-child(2) {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				text-decoration: line-through;
				color: #999999;
			}
		}

		.box1-top-right {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #999999;
		}
	}

	.line {
		height: 2rpx;
		background: #f5f6f7;
	}

	.box1-bottom {
		padding: 24rpx 0;
		box-sizing: border-box;
	}

	.tit {
		max-width: 420rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
		margin-bottom: 12rpx;
	}

	.price {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;

	}

	.btn {
		width: 196rpx;
		height: 78rpx;
		border: 2rpx solid #ed581d;
		border-radius: 12rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #ed581d;
		line-height: 78rpx;
	}
}

.box3 {
	background: #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 24rpx;
	box-sizing: border-box;

	.box3-text {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
		margin-bottom: 24rpx;
		margin-left: 14rpx;
	}

	.box3-code {
		image {
			width: 234rpx;
			height: 234rpx;
			margin-bottom: 60rpx;
		}
	}

	.mg24 {
		margin-bottom: 12rpx;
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
}

.status-text {
	font-size: 30rpx;
	font-family: PingFang SC, PingFang SC-Medium;
	font-weight: 500;
	color: #333333;
	margin: 0 24rpx 24rpx;

}

.list-item {
	height: 268rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 0 24rpx;
	box-sizing: border-box;
	// margin-top: 24rpx;
	margin: 24rpx;

	image {
		width: 220rpx;
		height: 220rpx;
		margin-right: 24rpx;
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
}
</style>