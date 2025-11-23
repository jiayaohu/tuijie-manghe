<template>
	<navbar back :title="'个人资料'" @onBack="goBack"></navbar>
	<view class="contain">
		<view class="poto" @click="upphoto">
			<image :src="$imgRoute + userInfo.avatar" mode="" />
			<view class="name">{{ userInfo.userName }}</view>
		</view>
		<view class="list">昵称
			<view class="lsit_box flex">
				<up-input inputAlign="right" placeholder="请输入内容" border="surround" v-model="userInfo.userName"
					@blur="change"></up-input>
			</view>
		</view>
		<view class="list">性别
			<view class="lsit_box flex">
				<picker @change="bindPickerChange" :range="array" range-key="text">
					<view class="uni-input">{{ index ? array[index].text : '暂无设置' }}</view>
				</picker>
				<image class="list-item-right" :src="imgUrl + '17.png'" mode=""></image>
			</view>
		</view>
		<view class="list">生日
			<view class="lsit_box flex">
				<view class="" v-if="!userInfo.birthday">
					<picker mode="date" :value="date" @change="bindDateChange">
						<view class="uni-input">{{ date }}</view>
					</picker>
				</view>
				<view class="uni-input" v-else>{{ userInfo.birthday }}</view>

				<image class="list-item-right" :src="imgUrl + '17.png'" mode=""></image>
			</view>
		</view>



	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				count: 5,
				value: 2,
				date: '请选择出生年月日',
				array: [{
						id: 0,
						text: '男'
					},
					{
						id: 1,
						text: '女'
					}

				],
				userInfo: null,
				index: 0
			};
		},
		onLoad(options) {
			this.userInfo = uni.getStorageSync('userInfo')
			this.index = this.userInfo.sex
			console.log('1');
		},
		methods: {
			upphoto() {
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
									that.$http(that.$api.yonghu.user, {
										avatar: imgRes
									}).then(res1 => {
										that.$toast('修改成功')
										that.$http(that.$api.user.userDetail, {}).then(
											res2 => {
												that.userInfo = res2.data
											})
									})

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
			change() {
				this.$http(this.$api.yonghu.user, {
					userName: this.userInfo.userName
				}).then(res1 => {
					this.$toast('修改成功')
					this.init_userinfor()
				})

			},
			goBack() {
				uni.navigateBack({
					delta: 1
				})
			},
			init_userinfor() {
				let that = this
				that.$http(that.$api.user.userDetail, {}).then(res1 => {
					this.userInfo = res1.data
					uni.setStorageSync('userInfo', res1.data)

				})
			},
			bindDateChange(e) {
				let that = this
				uni.showModal({
					title: '提示',
					content: '生日只能设置一次',
					success: function(res) {
						if (res.confirm) {
							that.date = e.detail.value
							console.log(e.detail.value);
							that.$http(that.$api.yonghu.user, {
								birthday: e.detail.value
							}).then(res1 => {
								that.$toast('修改成功')
								that.init_userinfor()
							})
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});

			},
			bindPickerChange(e) {
				console.log(e.detail.value);
				this.index = e.detail.value
				this.$http(this.$api.yonghu.user, {
					sex: e.detail.value
				}).then(res1 => {
					this.$toast('修改成功')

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
	::v-deep .u-border {
		border: none;
		display: flex;
		justify-content: flex-end;
	}

	::v-deep .u-input__content__field-wrapper {
		text-align: right !important;
	}

	input {
		text-align: right !important;
	}

	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx;
		box-sizing: border-box;

		.mg24 {
			margin: 24rpx;
		}

		.poto {
			text-align: center;

			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 50%;
			}

			.name {
				text-align: center;
				margin-top: 22rpx;
			}

		}

		.list {
			border-bottom: 2rpx solid #f4f4f4;
			display: flex;
			justify-content: space-between;
			align-items: center;
			padding: 30rpx 0;

			image {
				width: 42rpx;
				height: 42rpx;
			}

			.lsit_box {
				justify-content: flex-end;
				color: #666666;
			}

		}

		.list:last-child {
			border: none;
		}

	}
</style>