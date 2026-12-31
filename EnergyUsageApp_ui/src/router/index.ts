import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import EnergyMeters from '../components/EnergyMeters.vue';
import EnergyMeterDetail from '../components/EnergyMeterDetail.vue';
import EnergyReadings from '../components/EnergyReadings.vue';
import EnergyReadingDetail from '../components/EnergyReadingDetail.vue';
import EnergyTargets from '../components/EnergyTargets.vue';
import EnergyTargetDetail from '../components/EnergyTargetDetail.vue';
import EnergyCosts from '../components/EnergyCosts.vue';
import EnergyCostDetail from '../components/EnergyCostDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/energyMeters',
    name: 'EnergyMeters',
    component: EnergyMeters
  },
  {
    path: '/energyMeter/:id',
    name: 'EnergyMeterDetail',
    component: EnergyMeterDetail,
    props: true
  },
  {
    path: '/energyReadings',
    name: 'EnergyReadings',
    component: EnergyReadings
  },
  {
    path: '/energyReading/:id',
    name: 'EnergyReadingDetail',
    component: EnergyReadingDetail,
    props: true
  },
  {
    path: '/energyTargets',
    name: 'EnergyTargets',
    component: EnergyTargets
  },
  {
    path: '/energyTarget/:id',
    name: 'EnergyTargetDetail',
    component: EnergyTargetDetail,
    props: true
  },
  {
    path: '/energyCosts',
    name: 'EnergyCosts',
    component: EnergyCosts
  },
  {
    path: '/energyCost/:id',
    name: 'EnergyCostDetail',
    component: EnergyCostDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
