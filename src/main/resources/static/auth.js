let authMode = 'login';
function toggleAuthMode() {
  authMode = authMode === 'login' ? 'register' : 'login';
  const titleEl = document.getElementById('authTitle');
  const btnEl = document.getElementById('authBtn');
  const confirmWrap = document.getElementById('confirmField');
  const switchWrap = document.getElementById('authSwitch');
  if (!titleEl || !btnEl || !confirmWrap || !switchWrap) {
    console.error('DOM 元素id不匹配！');
    return;
  }
  if (authMode === 'login') {
    titleEl.textContent = '记账本';
    btnEl.textContent = '登录';
    confirmWrap.style.display = 'none';
    switchWrap.innerHTML = '还没有账号？<a href="javascript:void(0)" onclick="toggleAuthMode()">立即注册</a>';
  } else {
    titleEl.textContent = '注册账号';
    btnEl.textContent = '注册';
    confirmWrap.style.display = 'block';
    switchWrap.innerHTML = '已有账号？<a href="javascript:void(0)" onclick="toggleAuthMode()">立即登录</a>';
  }
}

async function handleAuth() {
  const usernameEl = document.getElementById('username');
  const passwordEl = document.getElementById('password');
  const errEl = document.getElementById('authError');
  if (!usernameEl || !passwordEl || !errEl) return;

  const username = usernameEl.value.trim();
  const password = passwordEl.value.trim();
  errEl.style.display = 'none';

  if (!username || !password) {
    errEl.textContent = '请输入用户名和密码';
    errEl.style.display = 'block';
    return;
  }

  if (authMode === 'register') {
    const confirmEl = document.getElementById('confirmPassword');
    if (!confirmEl) return;
    const confirm = confirmEl.value.trim();
    if (password !== confirm) {
      errEl.textContent = '两次密码不一致';
      errEl.style.display = 'block';
      return;
    }
  }

  // ==========改1：接口路径修正为/api==========
  const path = authMode === 'login' ? '/api/login' : '/api/register';
  try {
    const data = await api(path, 'POST', { username, password });
    console.log("后端完整返回数据：", data); // 强制打印，F12控制台必须看到这句输出

    if (authMode === 'login') {
      // ==========改2：判断success，不再等待token==========
      if (data.success) {
        localStorage.setItem('token', 'test_token_123');
        localStorage.setItem('username', username);
        enterApp();
      } else {
        errEl.textContent = data.msg;
        errEl.style.display = 'block';
        return;
      }
    } else {
      showToast('注册成功，请登录');
      toggleAuthMode();
    }
  } catch (e) {
    errEl.textContent = '请求失败，请检查后端是否启动';
    errEl.style.display = 'block';
    console.error("捕获异常：", e);
  }
}

async function api(path, method = 'GET', body = null) {
  // =========改3！！核对端口！后端是8081就写8081，是8082写8082！=========
  const baseUrl = "http://localhost:8082";
  const opt = {
    method,
    headers: { 'Content-Type': 'application/json' }
  };
  if (body) opt.body = JSON.stringify(body);
  const res = await fetch(baseUrl + path, opt);
  return res.json();
}

function showToast(msg) {
  alert(msg);
}

function enterApp() {
  const authPage = document.getElementById('authPage');
  const appPage = document.getElementById('app');
  if (authPage) authPage.style.display = 'none';
  if (appPage) appPage.style.display = 'block';
  if (typeof loadDashboard === 'function') {
    loadDashboard();
  }
}

