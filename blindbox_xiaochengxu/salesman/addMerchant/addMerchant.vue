<template>
	<navbar :title="'新增商家'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view class="input1 flex items-center justify-between">
			<view class="flex items-center" style="width: 100%;">
				<view class="input1-tip">城市</view>
				<Region class="address-box" :arr="cityarr?cityarr:'请选择城市'" @region="resgclick" />
				<!-- <view class="input1-con">请选择城市</view> -->
			</view>
			<image :src="imgUrl+'17.png'" mode=""></image>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center justify-between">
			<view class="flex items-center">
				<view class="input1-tip">商圈</view>
				<view class="input1-con" @click="selDistrict()">{{shopName||'请选择商圈'}}</view>
			</view>
			<image :src="imgUrl+'17.png'" mode=""></image>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">企业名称</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.name"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">商户简称</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.nickName"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2" style="margin-right: 84rpx;">联系人</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.contact"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">联系电话</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.phone"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">管理员手机号</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.managerPhone"
						@change="change"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="tiptext">详情图片</view>
		<view class="ImgContain">
			<view class="loopImg" v-for="(item,index) in imgList" :key="index">
				<image :src="$imgRoute+item" mode="" class="imgcon"></image>
				<image :src="imgUrl+'40.png'" mode="" class="close" @click="del(index)"></image>
			</view>
			<image :src="imgUrl+'41.png'" mode="" class="add" @click="addImg()"></image>
		</view>
	</view>
	<view class="btn" @click="submit()">确定</view>
	<view style="height: 30rpx;"></view>
	<u-picker :show="show" :columns="shopColumns" keyName="name" @cancel="cancel" @confirm="confirm"></u-picker>
</template>

<script>
	import Region from '/components/qc-region/qc-region.vue'
	export default {
		components: {
			Region
		},
		data() {
			return {
				imgUrl: this.$imgUrl,
				imgList: [],
				info: {
					provinceId: "",
					areaId: "",
					cityId: "", //城市id
					releId: "", //商圈id
					name: "", // 商家名称
					nickName: "", //简称
					contact: "", //联系人
					phone: "", //联系电话
					managerPhone: "", //管理员电话
					img: "" //门头照片
				},
				cityarr: '',
				address: {
					provinceId: '',
					cityId: '',
					areaId: '',

				},
				isOpenDistrict: false,
				show: false,
				shopColumns: [],
				shopName: '', //商圈名称
			};
		},
		onShow() {
			// this.getTradeAreaList()
		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			getTradeAreaList() {

			},
			resgclick(ele) {
				let that = this
				console.log(ele);
				let province_id = ele[0].code + '0000000000'
				let city_id = ele[1].code + '00000000'
				let area_id = ele[2].code + '000000'

				this.cityarr = [ele[0].name, ele[1].name, ele[2].name].join(' ')
				this.info = {
					...this.info,
					provinceId: province_id,
					cityId: city_id,
					areaId: area_id,
				}
				this.address = {
					...this.address,
					provinceId: province_id,
					cityId: city_id,
					areaId: area_id,
				}
				that.shopColumns = []
				this.$http(this.$api.business.getShopList, this.address).then(res => {
					that.shopColumns = [this.shopColumns.concat(res.data)]
				})
				this.isOpenDistrict = true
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
			cancel() {
				this.show = false
			},
			selDistrict() {
				if (this.isOpenDistrict) {
					// 选择商圈逻辑
					this.show = true
				} else {
					this.$toast('请先选择城市')
				}
			},
			addImg() {
				let that = this
				if (that.imgList.length >= 9) {
					that.$toast('商家详情图片最多添加9张')
					return
				}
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
									// let url = JSON.parse(uploadFileRes.data).data.url
									that.imgList.push(imgRes)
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
			del(index) {
				let list = this.imgList
				var arr = list.map((item, sub) => {
					if (index == sub) {
						list.splice(sub, 1);
					}
				})

			},
			submit() {

				if (this.imgList.length <= 0) {
					this.$toast('详情图片不能为空')
					return
				}
				// 
				if (this.info.cityId == "" || this.info.releId == "" || this.info.name == "" || this.info.nickName == "" ||
					this.info.contact == "" || this.info.phone == "" || this.info.managerPhone == "") {
					this.$toast('您有未填写的信息')
					return
				}
				let img
				if (this.imgList.length <= 1 && this.imgList.length != 0) {
					img = this.imgList[0]
				} else {
					img = this.imgList.join(",")
				}
				let info = {
					...this.info,
					img
				}
				console.log('传递参数', info);
				uni.showLoading({
					mask: true,
					title: '提交中'
				})
				this.$http(this.$api.business.addbusiness, info).then(res => {
					uni.hideLoading()
					if (res.code !== 200) {
						this.$toast(res.msg)
						return
					}
					this.$toast('提交成功')
					setTimeout(() => {
						uni.navigateBack()
					}, 1000)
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

	.address-box {
		flex: 1;
		// background: #f6f7f8;
		border-radius: 8rpx;
		// width: 76%;
	}
</style>