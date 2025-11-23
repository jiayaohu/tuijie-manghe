<template>
	<navbar :title="'商家认证'" back @onBack="goBack"></navbar>
	<view class="flex items-center failText" v-if="authStatus==1">
		审核失败原因：{{authContent}}

	</view>
	<view class="contain">

		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">公司名称</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.nickName"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="tiptext">营业执照</view>
		<view class="ImgContain">
			<view class="loopImg" v-for="(item, index) in info.licenceImgList" :key="index">
				<image :src="$imgRoute + item" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="del(index)"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg()"></image>
		</view>
	</view>
	<view class="btn" @click="submit()">确定</view>
	<view style="height: 30rpx;"></view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				imgList: [],
				dwbox: '',
				info: {
					id: "", //店铺id
					releId: "", //商圈id
					nickName: "",
					address: "",
					latitude: "",
					longitude: "",
					phone: "",
					licenceImg: "",
					licenceImgList: []
				},
				authStatus: 0,
				authContent: '',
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
			getdetail(id) {
				let objbox = JSON.parse(JSON.stringify(this.$api.business.getbusinessDetail))
				objbox.url = objbox.url + `/${id}`
				this.$http(objbox).then(res => {
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					let data = res.data
					this.authStatus = data.authStatus
					this.authContent = data.authContent
					this.info = {
						...this.info,
						id: data.id, //店铺id
						releId: data.releId, //商圈id
						nickName: data.nickName,
						address: data.address,
						latitude: data.latitude,
						longitude: data.longitude,
						phone: data.phone,
						licenceImgList: data.licenceImgList ? data.licenceImgList : []
					}
				})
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
									that.info.licenceImgList.push(imgRes)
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
				let list = this.info.licenceImgList
				var arr = list.map((item, sub) => {
					if (index == sub) {
						list.splice(sub, 1);
					}
				})
			},
			submit() {
				if (this.info.licenceImgList.length <= 0) {
					this.$toast('请选择图片')
					return
				}
				let licenceImg = this.info.licenceImgList.length == 1 ? this.info.licenceImgList[0] : this.info
					.licenceImgList.join(
						",")
				let info = {
					...this.info,
					licenceImg,
					licenceImgList: this.info.licenceImgList
				}
				uni.showLoading({
					mask: true,
					title: '提交中'
				})
				this.$http(this.$api.business.submitBusiness, info).then(res => {
					uni.hideLoading()
					if (res.code !== 200) {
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
	.failText {
		min-height: 80rpx;
		max-width: 100%;
		background: #f09072;
		padding: 0 24rpx;
		box-sizing: border-box;
		color: #ffffff;
		font-size: 30rpx;
	}

	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx 24rpx 1rpx;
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