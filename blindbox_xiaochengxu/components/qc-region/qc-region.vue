<template>
	<view>
		<picker mode="multiSelector" :range="region" range-key="name" :value="regionIndex" @change="pickerChange"
			@columnchange="pickerColumnchange">
			<view style="flex: 1;
				height: 90rpx;display: flex;
				align-items: center;" :class="{ 'pbox_hover': regionStr != '省、市、区' }">
				<view
					style="color: #333333;font-size: 15px;font-family: PingFang SC, PingFang SC-Regular;    font-weight: 400; text-align: left;"
					:style="{ color: color }">{{ arr ? arr : regionStr }}</view>

			</view>
		</picker>
	</view>
</template>
<script>
	import region from './pca-code.json';
	export default {
		data() {
			return {
				// 原数组
				oldRegion: region,
				// 处理后的数组
				region: [
					[],
					[],
					[]
				],
				// 选择省市区的下标Index  传则默认选中传递的
				regionIndex: [0, 0, 0],

				// 选择的id
				// previnceId: 11,
				// cityId: 1101,
				// countyId: 110101,

				// 省市区字符串
				regionStr: '省、市、区'
			};
		},
		props: {
			color: {
				type: [String],
				default: '#999'
			},
			// 组件高度
			height: {
				type: [Number],
				default: 92
			},
			arr: {
				type: [String],
				default: null
			},
			// 组件宽度
			width: {
				type: [Number],
				default: 710
			},
			// 省id
			previnceId: {
				type: [Number],
				default: 11
			},
			// 城市id
			cityId: {
				type: [Number],
				default: 1101
			},
			// 县区id
			countyId: {
				type: [Number],
				default: 110101
			},
			// 是否是为修改(true为修改)
			isRevise: {
				type: [Boolean],
				default: false
			}
		},
		onLoad(options) {
			console.log(this.arr, 'options');
		},
		methods: {
			pickerChange(e) {
				// console.log(e, '1');
				this.regionIndex = e.detail.value;
				this.regionStr = this.region[0][this.regionIndex[0]].name + ' ' + this.region[1][this.regionIndex[1]]
					.name + ' ' +
					this.region[2][this.regionIndex[2]].name;

				// 组件传值
				// this.$emit('region', [this.region[0][this.regionIndex[0]].name , this.region[1][this.regionIndex[1]].name,
				// 	this.region[2][this.regionIndex[2]].name]);
				this.$emit('region', [{
						name: this.region[0][this.regionIndex[0]].name,
						code: this.region[0][this.regionIndex[0]].code
					},
					{
						name: this.region[1][this.regionIndex[1]].name,
						code: this.region[1][this.regionIndex[1]].code
					},
					{
						name: this.region[2][this.regionIndex[2]].name,
						code: this.region[2][this.regionIndex[2]].code
					},
				]);
			},
			pickerColumnchange(e) {
				// console.log(e);
				// 第几列滑动
				// console.log(e.detail.column);
				// 第几列滑动的下标
				// console.log(e.detail.value)

				if (e.detail.column === 0) {
					// 声明城市数组
					let cityArr = [];
					let countyArr = [];
					// 设置下标
					this.regionIndex = [e.detail.value, 0, 0];
					// 改变城市列表
					this.region[1] = this.oldRegion[e.detail.value].children.map(item => {
						cityArr.push({
							name: item.name,
							code: item.code
						});
					})
					this.$set(this.region, 1, cityArr);
					// 改变县区列表
					this.oldRegion[e.detail.value].children[0].children.map(item => {
						countyArr.push({
							name: item.name,
							code: item.code
						});
					})
					this.$set(this.region, 2, countyArr);
				}
				if (e.detail.column === 1) {
					this.regionIndex[1] = e.detail.value;
					this.regionIndex[2] = 0;
					let countyArr = [];
					this.oldRegion[this.regionIndex[0]].children[this.regionIndex[1]].children.map(item => {
						countyArr.push({
							name: item.name,
							code: item.code
						});
					})
					this.$set(this.region, 2, countyArr);
				}
				if (e.detail.column === 2) {
					this.regionIndex[2] = e.detail.value;
				}
			}
		},
		created() {
			let provinceArr = [];
			let cityArr = [];

			this.oldRegion.map((item, index) => {
				this.region[0].push({
					name: item.name,
					code: item.code
				});
				if (this.previnceId == item.code) {
					provinceArr = item.children;
					this.regionIndex[0] = index;
				}
			})
			// console.log(provinceArr);
			provinceArr.map((item, index) => {
				this.region[1].push({
					name: item.name,
					code: item.code
				});
				if (this.cityId == item.code) {
					cityArr = item.children;
					this.regionIndex[1] = index;
				}
			})
			cityArr.map((item, index) => {
				this.region[2].push({
					name: item.name,
					code: item.code
				});
				if (this.countyId == item.code) {
					this.regionIndex[2] = index;
				}
			})
			if (this.isRevise) {
				this.regionStr = this.region[0][this.regionIndex[0]].name + ' ' + this.region[1][this.regionIndex[1]]
					.name + ' ' +
					this.region[2][this.regionIndex[2]].name;
			} else {
				this.regionStr = '省、市、区';
			}
		}
	}
</script>

<style lang="scss">
	::v-deep .uni-picker-container .uni-picker-action.uni-picker-action-confirm {
		float: right;
		color: #f95e00;
	}

	.list {

		// border-bottom: 1rpx solid #eee;
		padding: 0 8rpx;
		box-sizing: border-box;
		display: flex;
		flex-direction: row;
		align-items: center;
		justify-content: space-between;
		position: relative;

		.picker {
			flex: 1;
			height: 92rpx;


			.pbox {
				width: 50%;
				height: 92rpx;
				display: flex;
				flex-direction: row;
				align-items: center;
				justify-content: flex-start;
				color: #808080;

				.icon-you {
					font-size: 28rpx;
				}
			}

			.pbox_hover {
				color: #383838;
			}

		}

		.name {
			width: 168rpx;
			font-size: 32rpx;
			color: #383838;
		}

		.icon-you {
			font-size: 28rpx;
			color: #999999;
		}

		.input {
			flex: 1;
			height: 100%;
			line-height: 92rpx;
			color: #9080A1;
		}

		.textarea {
			flex: 1;
			height: 100%;
			color: #A9A9A9;
		}
	}
</style>