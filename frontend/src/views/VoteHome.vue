<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import Swal from 'sweetalert2'

const voteItems = ref([])

const fetchItems = async () => {
  try {
    const response = await axios.get('/api/votes/items')
    voteItems.value = response.data
  } catch (error) {
    console.error('取得資料失敗', error)
    Swal.fire('錯誤', '系統連線異常，無法取得清單', 'error')
  }
}

const castVote = async (itemNo, itemName) => {
  
  const { value: voterName } = await Swal.fire({
    title: `您即將投給「${itemName}」`,
    input: 'text',
    inputLabel: '請輸入您的姓名 (必填)',
    inputPlaceholder: '例如：王小明',
    showCancelButton: true,
    confirmButtonColor: '#009e96',
    cancelButtonColor: '#aaa',
    confirmButtonText: '確認送出',
    cancelButtonText: '取消',
    inputValidator: (value) => {
      if (!value || value.trim() === '') {
        return '姓名不能為空！'
      }
    }
  })

  if (voterName) {
    try {
      const response = await axios.post('/api/votes/cast', {
        itemNo: itemNo,
        voterName: voterName.trim()
      })
      
      if (response.data.status) {
        Swal.fire('投票成功！', `感謝 ${voterName} 的熱情參與！`, 'success')
        fetchItems() 
      }
    } catch (error) {
      console.error('投票失敗', error)
      Swal.fire('錯誤', '投票過程發生異常', 'error')
    }
  }
}

onMounted(() => {
  fetchItems()
})
</script>

<template>
  <div class="home-container">
    <div class="header-section">
      <h1 class="page-title">玉山銀行 - 線上投票系統</h1>
      <p class="subtitle">請選擇您心目中的選項！</p>
    </div>

    <div class="cards-wrapper">
      <div v-for="item in voteItems" :key="item.itemNo" class="vote-card">
        <h2 class="item-name">{{ item.itemName }}</h2>
        
        <div class="vote-count">
          目前得票：<span class="highlight-number">{{ item.voteCount }}</span> 票
        </div>
        
        <button class="btn-vote" @click="castVote(item.itemNo, item.itemName)">
          我要投票
        </button>
      </div>
    </div>
    
    <div v-if="voteItems.length === 0" class="empty-msg">
      目前尚未開放任何投票項目，請聯絡系統管理員。
    </div>
  </div>
</template>

<style scoped>
.home-container {
  max-width: 1000px;
  margin: 40px auto;
  font-family: 'Helvetica Neue', Arial, sans-serif;
  color: #333;
  padding: 0 20px;
}

.header-section {
  text-align: center;
  margin-bottom: 40px;
}

.page-title {
  color: #009e96; 
  font-size: 32px;
  margin-bottom: 10px;
}

.subtitle {
  color: #666;
  font-size: 18px;
}

.cards-wrapper {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 25px;
}

.vote-card {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
  text-align: center;
  border-top: 5px solid #009e96;
  transition: transform 0.2s, box-shadow 0.2s;
}

.vote-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0,0,0,0.12);
}

.item-name {
  font-size: 24px;
  color: #2c3e50;
  margin-bottom: 15px;
}

.vote-count {
  font-size: 16px;
  color: #555;
  margin-bottom: 25px;
}

.highlight-number {
  font-size: 28px;
  font-weight: bold;
  color: #ff9800; 
}

.btn-vote {
  width: 100%;
  padding: 12px;
  background-color: #009e96;
  color: white;
  border: none;
  border-radius: 8px;
  font-size: 18px;
  font-weight: bold;
  cursor: pointer;
  transition: background 0.3s;
}

.btn-vote:hover {
  background-color: #007a74;
}

.empty-msg {
  text-align: center;
  color: #888;
  font-size: 18px;
  margin-top: 50px;
}
</style>