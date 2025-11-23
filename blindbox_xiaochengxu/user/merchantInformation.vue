<template>
	<navbar :title="'商家资料'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view class="input1 flex items-center ">
			<view class="input1-tip">商圈</view>
			<view class="flex items-center justify-between" @click="show = true">
				<view class="uni-input" style="max-width: 50%;">{{ shopName||'请选择商圈' }}</view>
				<image :src="imgUrl + '17.png'" mode="" @click="show = true" style="margin-left: 270rpx;"></image>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">商家简称</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="
				info.nickName" @change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">商家地址</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.address"
						@change="change"></up-input></view>
			</view>
		</view>

		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">商家位置</view>
				<view class="input1-con"> <up-input placeholder="获取当前位置" border="none" v-model="dwbox" @change="change"
						disabled disabledColor="#fff"></up-input></view>
				<image @click="dw" class="dw" :src="imgUrl + 'icon6.png'" mode="" />
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">联系电话</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.phone"
						@change="change" type="number"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="tiptext">门店照片</view>
		<view class="ImgContain">
			<view class="loopImg" v-for="(item, index) in info.img" :key="index">
				<image :src="$imgRoute + item" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="del(index)"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg()"></image>
		</view>
		<!-- <view class="line"></view>
		<view class="tiptext">商家公众号</view>
		<view class="ImgContain">
			<view class="loopImg" v-if="info.gzhCode">
				<image :src="$imgRoute + info.gzhCode" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="info.gzhCode =''"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg2()"></image>
		</view>
		<view class="line"></view>
		<view class="tiptext">商家企业微信</view>
		<view class="ImgContain">
			<view class="loopImg" v-if="info.qywxCode">
				<image :src="$imgRoute + info.qywxCode" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="info.qywxCode =''"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg3()"></image>
		</view> -->
	</view>
	<view class="btn" @click="submit()">确定</view>
	<view style="height: 30rpx;"></view>
	<u-picker :show="show" :columns="shopColumns" keyName="name" @cancel="show = false" @confirm="confirm"></u-picker>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				imgList: [],
				dwbox: '',
				activesq: '',
				array: [{
						id: 0,
						text: '男'
					},
					{
						id: 1,
						text: '女'
					}
				],
				info: {
					id: "", //店铺id
					releId: "", //商圈id
					nickName: "",
					address: "",
					latitude: "",
					longitude: "",
					phone: "",
					img: "",
					gzhCode: '',
					qywxCode: '',
				},
				releId: '',
				detail: null,
				shopColumns: [],
				show: false,
				shopName: '',
			};
		},
		onShow() {



		},
		onLoad() {
			this.$http(this.$api.user.userDetail, {}).then(res1 => {
				this.info = {
					...this.info,
					id: res1.data.releId,
					releId: res1.data.releId,
				}
				this.getdetail(res1.data.releId)
			})
		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			confirm(e) {
				console.log(e.value[0]);
				let obj = e.value[0]
				this.shopName = obj.name
				this.info = {
					...this.info,
					releId: obj.id
				}
				this.show = false
			},
			getdetail(id) {
				let that = this
				let objbox = JSON.parse(JSON.stringify(this.$api.business.getbusinessDetail))
				objbox.url = objbox.url + `/${id}`
				this.$http(objbox).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					let data = res.data
					let address = {
						provinceId: data.provinceId,
						cityId: data.cityId,
						areaId: data.areaId,
					}
					that.$http(that.$api.business.getShopList, address).then(respoens => {
						that.shopColumns = [that.shopColumns.concat(respoens.data)]
						// console.log('fanhuidayin-----', );
						respoens.data.find(item => {
							if (item.id == data.releId) {
								this.shopName = item.name
								this.info = {
									...this.info,
									releId: item.id
								}
							}
						})
					})
					this.info = {
						...this.info,
						id: data.id, //店铺id
						releId: data.releId, //商圈id
						nickName: data.nickName,
						address: data.address,
						latitude: data.latitude,
						longitude: data.longitude,
						phone: data.phone,
						img: data.imgList,
						gzhCode: data.gzhCode,
						qywxCode: data.qywxCode,
					}
					this.dwbox = data.latitude + ',' + data.longitude
				})
			},
			dw() {
				wx.getLocation({
					type: 'wgs84', // 返回可以用于wx.openLocation的经纬度
					success: (res) => {
						const latitude = res.latitude;
						const longitude = res.longitude;
						this.dwbox = latitude + ',' + longitude
						this.info = {
							...this.info,
							latitude: latitude,
							longitude: longitude,
						}
						this.$toast('获取成功')
					},
					fail: (err) => {
						console.error('获取位置失败', err);
					}
				});
			},
			addImg() {
				let that = this
				// 从相册选择上传的照片
				uni.chooseImage({
					count: 6, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							mask: true,
							title: '上传中'
						})
						console.log('chooseImageRes', res.tempFilePaths);
						const tempFilePaths = res.tempFilePaths
						for (var i = 0; i < tempFilePaths.length; i++) {
							uni.uploadFile({
								url: that.$rootUrl + '/api/common/upload', //接口地址
								filePath: tempFilePaths[i],
								name: 'file',
								header: {
									'X-Requested-With': 'XMLHttpRequest',
									"Accept": "application/json",
									"Content-Type": "application/json; charset=UTF-8",
									"Authorization": uni.getStorageSync('token')
								},
								success: (uploadFileRes) => {
									uni.hideLoading()
									let imgRes = JSON.parse(uploadFileRes.data).data;
									console.log('uploadFileRes.data', uploadFileRes);
									console.log('imgRes', imgRes);

									that.info.img.push(imgRes)
									console.log('uploadGenjin', that.imgList);
								},
								fail: function(err) {
									uni.hideLoading()
									console.log('chooseImageErr', err);
								}
							});
						}
					},
					fail: function(err) {
						uni.hideLoading()
						console.log('chooseImageErr', err);
					}
				});
			},
			del(index, type) {
				// type 1封面图 2详情图片
				let list = this.info.img
				var arr = list.map((item, sub) => {
					if (index == sub) {
						list.splice(sub, 1);
					}
				})
			},
			addImg2() {
				let that = this
				// 从相册选择上传的照片
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							mask: true,
							title: '上传中'
						})
						console.log('chooseImageRes', res.tempFilePaths);
						// const tempFilePaths = res.tempFilePaths
						uni.uploadFile({
							url: that.$rootUrl + '/api/common/upload', //接口地址
							filePath: res.tempFilePaths[0],
							name: 'file',
							header: {
								'X-Requested-With': 'XMLHttpRequest',
								"Accept": "application/json",
								"Content-Type": "application/json; charset=UTF-8",
								"Authorization": uni.getStorageSync('token')
							},
							success: (uploadFileRes) => {
								uni.hideLoading()

								console.log('uploadFileRes.data', uploadFileRes);

								that.info = {
									...that.info,
									gzhCode: JSON.parse(uploadFileRes.data).data
								}
								console.log('that.gzhCode', that.info.gzhCode);



							},
							fail: function(err) {
								uni.hideLoading()
								console.log('chooseImageErr', err);
							}
						});
					},
					fail: function(err) {
						uni.hideLoading()
						console.log('chooseImageErr', err);
					}
				});
			},
			addImg3() {
				let that = this
				// 从相册选择上传的照片
				uni.chooseImage({
					count: 1, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							mask: true,
							title: '上传中'
						})
						console.log('chooseImageRes', res.tempFilePaths);
						// const tempFilePaths = res.tempFilePaths
						uni.uploadFile({
							url: that.$rootUrl + '/api/common/upload', //接口地址
							filePath: res.tempFilePaths[0],
							name: 'file',
							header: {
								'X-Requested-With': 'XMLHttpRequest',
								"Accept": "application/json",
								"Content-Type": "application/json; charset=UTF-8",
								"Authorization": uni.getStorageSync('token')
							},
							success: (uploadFileRes) => {
								uni.hideLoading()


								that.info = {
									...that.info,
									qywxCode: JSON.parse(uploadFileRes.data).data
								}
								console.log('that.qywxCode', that.info.qywxCode);



							},
							fail: function(err) {
								uni.hideLoading()
								console.log('chooseImageErr', err);
							}
						});
					},
					fail: function(err) {
						uni.hideLoading()
						console.log('chooseImageErr', err);
					}
				});
			},
			submit() {
				if (this.info.img.length <= 0) {
					this.$toast('请选择图片')
					return
				}
				let img = this.info.img.length == 1 ? this.info.img[0] : this.info.img.join(",")
				let info = {
					...this.info,
					img
				}
				uni.showLoading({
					mask: true,
					title: '提交中'
				})
				this.$http(this.$api.business.submitBusiness, info).then(res => {
					uni.hideLoading()
					if (res.code !== 0) {
						this.$toast(res.msg)
						return
					}
					this.$toast('提交成功')
				})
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
	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx 24rpx 24rpx;
		box-sizing: border-box;

		.tiptext {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
			margin-bottom: 24rpx;
		}

		.line {
			margin: 30rpx 0;
			height: 2rpx;
			background: #ededed;
		}

		.dw {
			position: absolute;
			right: 44rpx;
		}

		.input1 {
			.input1-tip {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				margin-right: 114rpx;
			}

			.input1-con {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}

			image {
				width: 42rpx;
				height: 42rpx;
			}

			.input1-tip2 {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				margin-right: 54rpx;
			}
		}

		.ImgContain {
			// margin: 0 24rpx;
			width: 100%;
			display: flex;
			justify-content: flex-start;
			flex-wrap: wrap;

			.loopImg {
				position: relative;
				width: 204rpx;
				height: 202rpx;
				margin-right: 16rpx;
				margin-bottom: 22rpx;

				.imgcon {
					width: 204rpx;
					height: 202rpx;
					border-radius: 6rpx;


					.add:nth-of-type(3n+0) {

						margin-right: 0;

					}
				}

				.close {
					position: absolute;
					top: 0;
					right: 0;
					width: 34rpx;
					height: 32rpx;
					z-index: 10;
				}
			}

			.loopImg:nth-child(3n) {

				margin-right: 0;

			}

			.add {
				width: 204rpx;
				height: 202rpx;
			}

		}
	}

	.btn {
		margin: 4rpx 24rpx;
		height: 90rpx;
		background: linear-gradient(270deg, #eb592b, #f09072);
		border-radius: 46rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #ffffff;
		line-height: 90rpx;
	}
</style>