<script setup>
import * as echarts from 'echarts'
import request from '@/utils/request.js'
import { onMounted } from 'vue'

async function renderChartWithData() {
    try {
        // 调用后端API
        const responseStudentDegreeData = await request.get('/report/studentDegreeData')
        const studentDegreeData = responseStudentDegreeData.data || responseStudentDegreeData
        const responseStudentCountData = await request.get('/report/studentCountData')
        const studentCountData = responseStudentCountData.data || responseStudentCountData
        
        // 初始化柱状图
        const barChart = echarts.init(document.getElementById('barChartContainer'))
        const barOption = {
            title: {
                text: '学员班级分布图(柱状图)'
            },
            tooltip: {},
            xAxis: {
                type: 'category',
                data: studentCountData.clazzList,
                axisLabel:{
                    interval:0,
                    rotate:45,
                    margin:10
                }
            },
            yAxis: {
                type: 'value'
            },
            series: [{
                name: '人数',
                type: 'bar',
                data: studentCountData.dataList
            }]
        }
        barChart.setOption(barOption)
        
        // 初始化饼状图
        const pieChart = echarts.init(document.getElementById('pieChartContainer'))
        // 准备饼图数据 - 修正数据引用错误
        const pieData = studentDegreeData.map(item => {
            return {
                name: item.name,
                value: item.value
            }
        })
        
        const pieOption = {
            title: {
                text: '学员学历分布图(饼图)',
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
                radius: '50%',
                data: pieData,
                label:{
                    show: true,
                    formatter: '{b}:{c}人'
                },
                labelLine:{
                    show: true
                },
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
    <div id="barChartContainer" style="width: 50%; height: 500px;"></div>
    <!-- 饼状图容器 -->
    <div id="pieChartContainer" style="width: 45%; height: 500px;"></div>
  </div>
</template>

<style scoped>
</style>
