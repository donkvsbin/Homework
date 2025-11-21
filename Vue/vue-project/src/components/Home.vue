<template>
  <div class="home-container">
    <!-- 导航栏 -->
    <nav class="navbar">
      <div class="nav-content">
        <!-- Logo区域 -->
        <div class="logo">
          <h1>我的网站</h1>
        </div>

        <!-- 导航菜单 -->
        <ul class="nav-menu">
          <li class="nav-item">
            <router-link to="/" class="nav-link">首页</router-link>
          </li>
          <li class="nav-item">
            <router-link to="/about" class="nav-link">关于</router-link>
          </li>
          <li class="nav-item">
            <router-link to="/services" class="nav-link">服务</router-link>
          </li>
          <li class="nav-item">
            <router-link to="/contact" class="nav-link">联系我们</router-link>
          </li>
        </ul>


        <!-- 移动端菜单按钮 -->
        <div class="menu-toggle" @click="toggleMenu">
          <span></span>
          <span></span>
          <span></span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <h2>欢迎来到首页</h2>
      <p>这是一个简单的导航栏示例</p>
      <router-link to="/Test" class="nav-link">联系我们</router-link>
    </main>
  </div>
</template>

<script>
import router from '@/router';
export default {
  name: 'Home',
  data() {
    return {
      menuOpen: false
    }
  },
  methods: {
    toggleMenu() {
      this.menuOpen = !this.menuOpen
      const navMenu = document.querySelector('.nav-menu')
      navMenu.classList.toggle('active')
    }
  }
}
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.home-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

/* 导航栏样式 */
.navbar {
  background-color: #2c3e50;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.nav-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem 2rem;
}

/* Logo样式 */
.logo h1 {
  color: #fff;
  font-size: 1.5rem;
  font-weight: 600;
}

/* 导航菜单样式 */
.nav-menu {
  display: flex;
  list-style: none;
  gap: 2rem;
}

.nav-item {
  position: relative;
}

.nav-link {
  color: #ecf0f1;
  text-decoration: none;
  font-size: 1rem;
  padding: 0.5rem 1rem;
  transition: all 0.3s ease;
  border-radius: 4px;
}

.nav-link:hover {
  color: #3498db;
  background-color: rgba(52, 152, 219, 0.1);
}

.nav-link.active,
.nav-link.router-link-active,
.nav-link.router-link-exact-active {
  color: #3498db;
  font-weight: 500;
}

/* 移动端菜单按钮 */
.menu-toggle {
  display: none;
  flex-direction: column;
  cursor: pointer;
  gap: 4px;
}

.menu-toggle span {
  width: 25px;
  height: 3px;
  background-color: #fff;
  transition: all 0.3s ease;
  border-radius: 2px;
}

/* 主内容区域 */
.main-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 4rem 2rem;
  text-align: center;
}

.main-content h2 {
  color: #2c3e50;
  font-size: 2.5rem;
  margin-bottom: 1rem;
}

.main-content p {
  color: #7f8c8d;
  font-size: 1.2rem;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .nav-menu {
    position: fixed;
    left: -100%;
    top: 70px;
    flex-direction: column;
    background-color: #2c3e50;
    width: 100%;
    text-align: center;
    transition: 0.3s;
    box-shadow: 0 10px 27px rgba(0, 0, 0, 0.05);
    gap: 0;
    padding: 1rem 0;
  }

  .nav-menu.active {
    left: 0;
  }

  .nav-item {
    margin: 0.5rem 0;
  }

  .menu-toggle {
    display: flex;
  }

  .main-content h2 {
    font-size: 2rem;
  }

  .main-content p {
    font-size: 1rem;
  }
}
</style>
