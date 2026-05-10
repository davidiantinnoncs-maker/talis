<script setup>
import * as echarts from 'echarts'
import request from '@/utils/request.js'
import { onMounted } from 'vue'

async function renderChartWithData() {
    try {
        // 调用后端API
        const responseEmpJob = await request.get('/report/empJobData')
        const empData = responseEmpJob.data || responseEmpJob
        const responseEmpGender = await request.get('/report/empGenderData')
        const genderData = responseEmpGender.data || responseEmpGender
        
        // 初始化柱状图
        const barChart = echarts.init(document.getElementById('barChartContainer'))
        const barOption = {
            title: {
                text: '员工职位统计(柱状图)'
            },
            tooltip: {},
            xAxis: {
                type: 'category',
                data: empData.jobList
            },
            yAxis: {
                type: 'value'
            },
            series: [{
                name: '人数',
                type: 'bar',
                data: empData.dataList
            }]
        }
        barChart.setOption(barOption)
        
        // 初始化饼状图
        const pieChart = echarts.init(document.getElementById('pieChartContainer'))
        // 准备饼图数据 - 修正数据引用错误
        const pieData = genderData.map(item => {
            return {
                name: item.name,
                value: item.value
            }
        })
        
        const pieOption = {
            title: {
                text: '员工性别分布(饼图)',
                left: 'center'
            },
            tooltip: {
                trigger: 'item'
            },
            legend: {
                orient: 'vertical',
                left: 'right'
            },
            series: [{
                name: '人数',
                type: 'pie',
                radius: '60%',
                data: pieData,
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
            }]
        }
        pieChart.setOption(pieOption)
    } catch (error) {
        console.error('获取数据失败:', error)
    }
}

onMounted(() => {
    renderChartWithData()
})
</script>

<template>
  <div style="display: flex; flex-wrap: wrap;">
    <!-- 柱状图容器 -->
    <div id="barChartContainer" style="width: 45%; height: 500px;"></div>
    <!-- 饼状图容器 -->
    <div id="pieChartContainer" style="width: 45%; height: 500px;"></div>
  </div>
</template>

<style scoped>
</style>
