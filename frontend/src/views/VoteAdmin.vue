<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import Swal from 'sweetalert2'

const voteItems = ref([]) 
const newItemName = ref('') 

const fetchItems = async () => {
  try {
    const response = await axios.get('/api/votes/items')
    voteItems.value = response.data
  } catch (error) {
    console.error('取得資料失敗', error)
    Swal.fire('錯誤', '無法取得投票清單，請確認後端是否啟動', 'error')
  }
}

const addItem = async () => {
  if (!newItemName.value.trim()) {
    Swal.fire('提示', '請輸入項目名稱', 'warning')
    return
  }

  try {
    const response = await axios.post('/api/votes/item', {
      itemName: newItemName.value
    })
    
    if (response.data.status) {
      Swal.fire('成功', response.data.message, 'success')
      newItemName.value = ''
      fetchItems() 
    }
  } catch (error) {
    console.error('新增失敗', error)
    Swal.fire('錯誤', '新增失敗，請稍後再試', 'error')
  }
}


const deleteItem = async (itemNo) => {
  const result = await Swal.fire({
    title: '確定要刪除嗎？',
    text: "刪除後，該項目的所有投票紀錄也會一併消失！",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#d33',
    cancelButtonColor: '#3085d6',
    confirmButtonText: '是的，刪除它！',
    cancelButtonText: '取消'
  })

  if (result.isConfirmed) {
    try {
      const response = await axios.delete(`/api/votes/${itemNo}`)
      if (response.data.status) {
        Swal.fire('已刪除', response.data.message, 'success')
        fetchItems()
      }
    } catch (error) {
      console.error('刪除失敗', error)
      Swal.fire('錯誤', '刪除失敗', 'error')
    }
  }
}

onMounted(() => {
  fetchItems()
})
</script>

<template>
  <div class="admin-container">
    <h1 class="page-title">玉山銀行 - 投票後台管理</h1>

    <div class="add-section">
      <input 
        v-model="newItemName" 
        type="text" 
        placeholder="請輸入新的投票選項名稱..."
        @keyup.enter="addItem"
      />
      <button class="btn-add" @click="addItem">新增選項</button>
    </div>

    <div class="list-section">
      <table class="vote-table">
        <thead>
          <tr>
            <th>編號</th>
            <th>選項名稱</th>
            <th>目前得票數</th>
            <th>管理操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="voteItems.length === 0">
            <td colspan="4" class="empty-msg">目前沒有任何投票項目，請從上方新增。</td>
          </tr>
          <tr v-for="item in voteItems" :key="item.itemNo">
            <td>{{ item.itemNo }}</td>
            <td>{{ item.itemName }}</td>
            <td><span class="badge">{{ item.voteCount }}</span></td>
            <td>
              <button class="btn-delete" @click="deleteItem(item.itemNo)">刪除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style scoped>
.admin-container {
  max-width: 800px;
  margin: 40px auto;
  font-family: 'Helvetica Neue', Arial, sans-serif;
  color: #333;
}

.page-title {
  text-align: center;
  color: #009e96; /* 玉山綠 */
  margin-bottom: 30px;
}

.add-section {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
}

.add-section input {
  flex: 1;
  padding: 12px;
  font-size: 16px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.btn-add {
  padding: 12px 24px;
  background-color: #009e96;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
  transition: background 0.3s;
}

.btn-add:hover {
  background-color: #007a74;
}

.vote-table {
  width: 100%;
  border-collapse: collapse;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  background: white;
}

.vote-table th, .vote-table td {
  padding: 15px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.vote-table th {
  background-color: #f8f9fa;
  font-weight: bold;
}

.badge {
  background-color: #ff9800;
  color: white;
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 14px;
}

.btn-delete {
  padding: 6px 12px;
  background-color: #dc3545;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.btn-delete:hover {
  background-color: #c82333;
}

.empty-msg {
  text-align: center;
  color: #888;
  padding: 30px !important;
}
</style>