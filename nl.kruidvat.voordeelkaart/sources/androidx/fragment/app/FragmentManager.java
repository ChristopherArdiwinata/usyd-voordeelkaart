package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.util.Consumer;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.p0;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.contract.ActivityResultContract;
import c8.b;
import com.adyen.checkout.components.core.Address;
import f0.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentManager {
    private static boolean U = false;
    static boolean V = true;
    Fragment A;
    private ActivityResultLauncher<Intent> F;
    private ActivityResultLauncher<f0.e> G;
    private ActivityResultLauncher<String[]> H;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private ArrayList<androidx.fragment.app.a> O;
    private ArrayList<Boolean> P;
    private ArrayList<Fragment> Q;
    private k0 R;
    private b.c S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6962b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f6965e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f6967g;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private z<?> f6984x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private w f6985y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Fragment f6986z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<n> f6961a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0 f6963c = new o0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f6964d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0 f6966f = new a0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.fragment.app.a f6968h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f6969i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.view.b0 f6970j = new b(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f6971k = new AtomicInteger();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, androidx.fragment.app.c> f6972l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, Bundle> f6973m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map<String, Object> f6974n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<m> f6975o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b0 f6976p = new b0(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CopyOnWriteArrayList<l0> f6977q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Consumer<Configuration> f6978r = new Consumer() { // from class: androidx.fragment.app.c0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.f(this.f7035a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Consumer<Integer> f6979s = new Consumer() { // from class: androidx.fragment.app.d0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.a(this.f7038a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Consumer<androidx.core.app.j> f6980t = new Consumer() { // from class: androidx.fragment.app.e0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.e(this.f7042a, (androidx.core.app.j) obj);
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Consumer<androidx.core.app.u> f6981u = new Consumer() { // from class: androidx.fragment.app.f0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.d(this.f7091a, (androidx.core.app.u) obj);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final MenuProvider f6982v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6983w = -1;
    private y B = null;
    private y C = new d();
    private z0 D = null;
    private z0 E = new e();
    ArrayDeque<l> I = new ArrayDeque<>();
    private Runnable T = new f();

    class a implements ActivityResultCallback<Map<String, Boolean>> {
        a() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = ((Boolean) arrayList.get(i11)).booleanValue() ? 0 : -1;
            }
            l lVarPollFirst = FragmentManager.this.I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVarPollFirst.f6997a;
            int i12 = lVarPollFirst.f6998b;
            Fragment fragmentI = FragmentManager.this.f6963c.i(str);
            if (fragmentI != null) {
                fragmentI.onRequestPermissionsResult(i12, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends androidx.view.b0 {
        b(boolean z11) {
            super(z11);
        }

        @Override // androidx.view.b0
        public void handleOnBackCancelled() {
            if (FragmentManager.M0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.r();
            }
        }

        @Override // androidx.view.b0
        public void handleOnBackPressed() {
            if (FragmentManager.M0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager.this.I0();
        }

        @Override // androidx.view.b0
        public void handleOnBackProgressed(@NonNull androidx.view.b bVar) {
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.f6968h != null) {
                Iterator<y0> it = fragmentManager.x(new ArrayList<>(Collections.singletonList(FragmentManager.this.f6968h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().A(bVar);
                }
                Iterator<m> it2 = FragmentManager.this.f6975o.iterator();
                while (it2.hasNext()) {
                    it2.next().a(bVar);
                }
            }
        }

        @Override // androidx.view.b0
        public void handleOnBackStarted(@NonNull androidx.view.b bVar) {
            if (FragmentManager.M0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + FragmentManager.V + " fragment manager " + FragmentManager.this);
            }
            if (FragmentManager.V) {
                FragmentManager.this.a0();
                FragmentManager.this.j1();
            }
        }
    }

    class c implements MenuProvider {
        c() {
        }

        @Override // androidx.core.view.MenuProvider
        public void a(@NonNull Menu menu) {
            FragmentManager.this.N(menu);
        }

        @Override // androidx.core.view.MenuProvider
        public void b(@NonNull Menu menu) {
            FragmentManager.this.R(menu);
        }

        @Override // androidx.core.view.MenuProvider
        public boolean c(@NonNull MenuItem menuItem) {
            return FragmentManager.this.M(menuItem);
        }

        @Override // androidx.core.view.MenuProvider
        public void d(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            FragmentManager.this.F(menu, menuInflater);
        }
    }

    class d extends y {
        d() {
        }

        @Override // androidx.fragment.app.y
        @NonNull
        public Fragment a(@NonNull ClassLoader classLoader, @NonNull String str) {
            return FragmentManager.this.z0().b(FragmentManager.this.z0().getContext(), str, null);
        }
    }

    class e implements z0 {
        e() {
        }

        @Override // androidx.fragment.app.z0
        @NonNull
        public y0 a(@NonNull ViewGroup viewGroup) {
            return new androidx.fragment.app.f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.d0(true);
        }
    }

    class g implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f6993a;

        g(Fragment fragment) {
            this.f6993a = fragment;
        }

        @Override // androidx.fragment.app.l0
        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            this.f6993a.onAttachFragment(fragment);
        }
    }

    class h implements ActivityResultCallback<f0.a> {
        h() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.a aVar) {
            l lVarPollLast = FragmentManager.this.I.pollLast();
            if (lVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVarPollLast.f6997a;
            int i11 = lVarPollLast.f6998b;
            Fragment fragmentI = FragmentManager.this.f6963c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i11, aVar.getCom.adyen.checkout.components.core.internal.data.model.StatusResponse.RESULT_CODE java.lang.String(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements ActivityResultCallback<f0.a> {
        i() {
        }

        @Override // androidx.view.result.ActivityResultCallback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(f0.a aVar) {
            l lVarPollFirst = FragmentManager.this.I.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVarPollFirst.f6997a;
            int i11 = lVarPollFirst.f6998b;
            Fragment fragmentI = FragmentManager.this.f6963c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i11, aVar.getCom.adyen.checkout.components.core.internal.data.model.StatusResponse.RESULT_CODE java.lang.String(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends ActivityResultContract<f0.e, f0.a> {
        j() {
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        @NonNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(@NonNull Context context, f0.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = eVar.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.a(eVar.getIntentSender()).b(null).c(eVar.getFlagsValues(), eVar.getFlagsMask()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // androidx.view.result.contract.ActivityResultContract
        @NonNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public f0.a c(int i11, Intent intent) {
            return new f0.a(i11, intent);
        }
    }

    interface n {
        boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    private class o implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f6999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f7001c;

        o(String str, int i11, int i12) {
            this.f6999a = str;
            this.f7000b = i11;
            this.f7001c = i12;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.A;
            if (fragment == null || this.f7000b >= 0 || this.f6999a != null || !fragment.getChildFragmentManager().e1()) {
                return FragmentManager.this.h1(arrayList, arrayList2, this.f6999a, this.f7000b, this.f7001c);
            }
            return false;
        }
    }

    class p implements n {
        p() {
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            boolean zI1 = FragmentManager.this.i1(arrayList, arrayList2);
            if (!FragmentManager.this.f6975o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<androidx.fragment.app.a> it = arrayList.iterator();
                while (it.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.p0(it.next()));
                }
                for (m mVar : FragmentManager.this.f6975o) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        mVar.c((Fragment) it2.next(), zBooleanValue);
                    }
                }
            }
            return zI1;
        }
    }

    private class q implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7004a;

        q(@NonNull String str) {
            this.f7004a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.q1(arrayList, arrayList2, this.f7004a);
        }
    }

    private class r implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7006a;

        r(@NonNull String str) {
            this.f7006a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.v1(arrayList, arrayList2, this.f7006a);
        }
    }

    private void A1(@NonNull Fragment fragment) {
        ViewGroup viewGroupV0 = v0(fragment);
        if (viewGroupV0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        int i11 = b8.b.f9860c;
        if (viewGroupV0.getTag(i11) == null) {
            viewGroupV0.setTag(i11, fragment);
        }
        ((Fragment) viewGroupV0.getTag(i11)).setPopDirection(fragment.getPopDirection());
    }

    private void C1() {
        Iterator<n0> it = this.f6963c.k().iterator();
        while (it.hasNext()) {
            a1(it.next());
        }
    }

    private void D1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new v0("FragmentManager"));
        z<?> zVar = this.f6984x;
        if (zVar != null) {
            try {
                zVar.i("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e11) {
                Log.e("FragmentManager", "Failed dumping state", e11);
                throw runtimeException;
            }
        }
        try {
            Z("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e12) {
            Log.e("FragmentManager", "Failed dumping state", e12);
            throw runtimeException;
        }
    }

    private void F1() {
        synchronized (this.f6961a) {
            try {
                if (!this.f6961a.isEmpty()) {
                    this.f6970j.setEnabled(true);
                    if (M0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z11 = s0() > 0 && R0(this.f6986z);
                if (M0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z11);
                }
                this.f6970j.setEnabled(z11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static Fragment G0(@NonNull View view) {
        Object tag = view.getTag(b8.b.f9858a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean M0(int i11) {
        return U || Log.isLoggable("FragmentManager", i11);
    }

    private boolean N0(@NonNull Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.s();
    }

    private void O(Fragment fragment) {
        if (fragment == null || !fragment.equals(i0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private boolean O0() {
        Fragment fragment = this.f6986z;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f6986z.getParentFragmentManager().O0();
    }

    private void V(int i11) {
        try {
            this.f6962b = true;
            this.f6963c.d(i11);
            X0(i11, false);
            Iterator<y0> it = w().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
            this.f6962b = false;
            d0(true);
        } catch (Throwable th2) {
            this.f6962b = false;
            throw th2;
        }
    }

    private void Y() {
        if (this.N) {
            this.N = false;
            C1();
        }
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.O0() && num.intValue() == 80) {
            fragmentManager.I(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        Iterator<y0> it = w().iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager) {
        Iterator<m> it = fragmentManager.f6975o.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    private void c0(boolean z11) {
        if (this.f6962b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f6984x == null) {
            if (!this.M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f6984x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z11) {
            t();
        }
        if (this.O == null) {
            this.O = new ArrayList<>();
            this.P = new ArrayList<>();
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, androidx.core.app.u uVar) {
        if (fragmentManager.O0()) {
            fragmentManager.Q(uVar.getIsInPictureInPictureMode(), false);
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, androidx.core.app.j jVar) {
        if (fragmentManager.O0()) {
            fragmentManager.J(jVar.getIsInMultiWindowMode(), false);
        }
    }

    public static /* synthetic */ void f(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.O0()) {
            fragmentManager.C(configuration, false);
        }
    }

    private static void f0(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i11, int i12) {
        while (i11 < i12) {
            androidx.fragment.app.a aVar = arrayList.get(i11);
            if (arrayList2.get(i11).booleanValue()) {
                aVar.u(-1);
                aVar.A();
            } else {
                aVar.u(1);
                aVar.z();
            }
            i11++;
        }
    }

    private void g0(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i11, int i12) {
        boolean z11 = arrayList.get(i11).f7176r;
        ArrayList<Fragment> arrayList3 = this.Q;
        if (arrayList3 == null) {
            this.Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Q.addAll(this.f6963c.o());
        Fragment fragmentD0 = D0();
        boolean z12 = false;
        for (int i13 = i11; i13 < i12; i13++) {
            androidx.fragment.app.a aVar = arrayList.get(i13);
            fragmentD0 = !arrayList2.get(i13).booleanValue() ? aVar.B(this.Q, fragmentD0) : aVar.E(this.Q, fragmentD0);
            z12 = z12 || aVar.f7167i;
        }
        this.Q.clear();
        if (!z11 && this.f6983w >= 1) {
            for (int i14 = i11; i14 < i12; i14++) {
                Iterator<p0.a> it = arrayList.get(i14).f7161c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f7179b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f6963c.r(y(fragment));
                    }
                }
            }
        }
        f0(arrayList, arrayList2, i11, i12);
        boolean zBooleanValue = arrayList2.get(i12 - 1).booleanValue();
        if (z12 && !this.f6975o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<androidx.fragment.app.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(p0(it2.next()));
            }
            if (this.f6968h == null) {
                for (m mVar : this.f6975o) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        mVar.c((Fragment) it3.next(), zBooleanValue);
                    }
                }
                for (m mVar2 : this.f6975o) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        mVar2.b((Fragment) it4.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i15 = i11; i15 < i12; i15++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i15);
            if (zBooleanValue) {
                for (int size = aVar2.f7161c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.f7161c.get(size).f7179b;
                    if (fragment2 != null) {
                        y(fragment2).m();
                    }
                }
            } else {
                Iterator<p0.a> it5 = aVar2.f7161c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment3 = it5.next().f7179b;
                    if (fragment3 != null) {
                        y(fragment3).m();
                    }
                }
            }
        }
        X0(this.f6983w, true);
        for (y0 y0Var : x(arrayList, i11, i12)) {
            y0Var.D(zBooleanValue);
            y0Var.z();
            y0Var.n();
        }
        while (i11 < i12) {
            androidx.fragment.app.a aVar3 = arrayList.get(i11);
            if (arrayList2.get(i11).booleanValue() && aVar3.f7010v >= 0) {
                aVar3.f7010v = -1;
            }
            aVar3.D();
            i11++;
        }
        if (z12) {
            o1();
        }
    }

    private boolean g1(String str, int i11, int i12) {
        d0(false);
        c0(true);
        Fragment fragment = this.A;
        if (fragment != null && i11 < 0 && str == null && fragment.getChildFragmentManager().e1()) {
            return true;
        }
        boolean zH1 = h1(this.O, this.P, str, i11, i12);
        if (zH1) {
            this.f6962b = true;
            try {
                m1(this.O, this.P);
            } finally {
                u();
            }
        }
        F1();
        Y();
        this.f6963c.b();
        return zH1;
    }

    private int j0(String str, int i11, boolean z11) {
        if (this.f6964d.isEmpty()) {
            return -1;
        }
        if (str == null && i11 < 0) {
            if (z11) {
                return 0;
            }
            return this.f6964d.size() - 1;
        }
        int size = this.f6964d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = this.f6964d.get(size);
            if ((str != null && str.equals(aVar.C())) || (i11 >= 0 && i11 == aVar.f7010v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z11) {
            if (size == this.f6964d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = this.f6964d.get(size - 1);
            if ((str == null || !str.equals(aVar2.C())) && (i11 < 0 || i11 != aVar2.f7010v)) {
                break;
            }
            size--;
        }
        return size;
    }

    @NonNull
    public static <F extends Fragment> F k0(@NonNull View view) {
        F f11 = (F) n0(view);
        if (f11 != null) {
            return f11;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    @NonNull
    public static FragmentManager m0(@NonNull View view) {
        u uVar;
        Fragment fragmentN0 = n0(view);
        if (fragmentN0 != null) {
            if (fragmentN0.isAdded()) {
                return fragmentN0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentN0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                uVar = null;
                break;
            }
            if (context instanceof u) {
                uVar = (u) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (uVar != null) {
            return uVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    private void m1(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            if (!arrayList.get(i11).f7176r) {
                if (i12 != i11) {
                    g0(arrayList, arrayList2, i12, i11);
                }
                i12 = i11 + 1;
                if (arrayList2.get(i11).booleanValue()) {
                    while (i12 < size && arrayList2.get(i12).booleanValue() && !arrayList.get(i12).f7176r) {
                        i12++;
                    }
                }
                g0(arrayList, arrayList2, i11, i12);
                i11 = i12 - 1;
            }
            i11++;
        }
        if (i12 != size) {
            g0(arrayList, arrayList2, i12, size);
        }
    }

    static Fragment n0(@NonNull View view) {
        while (view != null) {
            Fragment fragmentG0 = G0(view);
            if (fragmentG0 != null) {
                return fragmentG0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void o0() {
        Iterator<y0> it = w().iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    private void o1() {
        for (int i11 = 0; i11 < this.f6975o.size(); i11++) {
            this.f6975o.get(i11).onBackStackChanged();
        }
    }

    private boolean q0(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f6961a) {
            if (this.f6961a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f6961a.size();
                boolean zA = false;
                for (int i11 = 0; i11 < size; i11++) {
                    zA |= this.f6961a.get(i11).a(arrayList, arrayList2);
                }
                return zA;
            } finally {
                this.f6961a.clear();
                this.f6984x.getHandler().removeCallbacks(this.T);
            }
        }
    }

    static int s1(int i11) {
        if (i11 == 4097) {
            return 8194;
        }
        if (i11 == 8194) {
            return 4097;
        }
        if (i11 == 8197) {
            return 4100;
        }
        if (i11 != 4099) {
            return i11 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private void t() {
        if (T0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @NonNull
    private k0 t0(@NonNull Fragment fragment) {
        return this.R.z(fragment);
    }

    private void u() {
        this.f6962b = false;
        this.P.clear();
        this.O.clear();
    }

    private void v() {
        z<?> zVar = this.f6984x;
        if (zVar instanceof g1 ? this.f6963c.p().D() : zVar.getContext() instanceof Activity ? !((Activity) this.f6984x.getContext()).isChangingConfigurations() : true) {
            Iterator<androidx.fragment.app.c> it = this.f6972l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f7033a.iterator();
                while (it2.hasNext()) {
                    this.f6963c.p().v(it2.next(), false);
                }
            }
        }
    }

    private ViewGroup v0(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f6985y.d()) {
            View viewC = this.f6985y.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    private Set<y0> w() {
        HashSet hashSet = new HashSet();
        Iterator<n0> it = this.f6963c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().mContainer;
            if (viewGroup != null) {
                hashSet.add(y0.v(viewGroup, E0()));
            }
        }
        return hashSet;
    }

    void A() {
        this.K = false;
        this.L = false;
        this.R.F(false);
        V(4);
    }

    @NonNull
    LayoutInflater.Factory2 A0() {
        return this.f6966f;
    }

    void B() {
        this.K = false;
        this.L = false;
        this.R.F(false);
        V(0);
    }

    @NonNull
    b0 B0() {
        return this.f6976p;
    }

    void B1(@NonNull Fragment fragment) {
        if (M0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void C(@NonNull Configuration configuration, boolean z11) {
        if (z11 && (this.f6984x instanceof b7.b)) {
            D1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z11) {
                    fragment.mChildFragmentManager.C(configuration, true);
                }
            }
        }
    }

    Fragment C0() {
        return this.f6986z;
    }

    boolean D(@NonNull MenuItem menuItem) {
        if (this.f6983w < 1) {
            return false;
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public Fragment D0() {
        return this.A;
    }

    void E() {
        this.K = false;
        this.L = false;
        this.R.F(false);
        V(1);
    }

    @NonNull
    z0 E0() {
        z0 z0Var = this.D;
        if (z0Var != null) {
            return z0Var;
        }
        Fragment fragment = this.f6986z;
        return fragment != null ? fragment.mFragmentManager.E0() : this.E;
    }

    public void E1(@NonNull k kVar) {
        this.f6976p.p(kVar);
    }

    boolean F(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f6983w < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z11 = false;
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null && Q0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z11 = true;
            }
        }
        if (this.f6965e != null) {
            for (int i11 = 0; i11 < this.f6965e.size(); i11++) {
                Fragment fragment2 = this.f6965e.get(i11);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f6965e = arrayList;
        return z11;
    }

    public b.c F0() {
        return this.S;
    }

    void G() {
        this.M = true;
        d0(true);
        a0();
        v();
        V(-1);
        Object obj = this.f6984x;
        if (obj instanceof b7.c) {
            ((b7.c) obj).removeOnTrimMemoryListener(this.f6979s);
        }
        Object obj2 = this.f6984x;
        if (obj2 instanceof b7.b) {
            ((b7.b) obj2).removeOnConfigurationChangedListener(this.f6978r);
        }
        Object obj3 = this.f6984x;
        if (obj3 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj3).removeOnMultiWindowModeChangedListener(this.f6980t);
        }
        Object obj4 = this.f6984x;
        if (obj4 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj4).removeOnPictureInPictureModeChangedListener(this.f6981u);
        }
        Object obj5 = this.f6984x;
        if ((obj5 instanceof androidx.core.view.q) && this.f6986z == null) {
            ((androidx.core.view.q) obj5).removeMenuProvider(this.f6982v);
        }
        this.f6984x = null;
        this.f6985y = null;
        this.f6986z = null;
        if (this.f6967g != null) {
            this.f6970j.remove();
            this.f6967g = null;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = this.F;
        if (activityResultLauncher != null) {
            activityResultLauncher.c();
            this.G.c();
            this.H.c();
        }
    }

    void H() {
        V(1);
    }

    @NonNull
    ViewModelStore H0(@NonNull Fragment fragment) {
        return this.R.C(fragment);
    }

    void I(boolean z11) {
        if (z11 && (this.f6984x instanceof b7.c)) {
            D1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z11) {
                    fragment.mChildFragmentManager.I(true);
                }
            }
        }
    }

    void I0() {
        this.f6969i = true;
        d0(true);
        this.f6969i = false;
        if (!V || this.f6968h == null) {
            if (this.f6970j.getIsEnabled()) {
                if (M0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                e1();
                return;
            } else {
                if (M0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f6967g.l();
                return;
            }
        }
        if (!this.f6975o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(p0(this.f6968h));
            for (m mVar : this.f6975o) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    mVar.b((Fragment) it.next(), true);
                }
            }
        }
        Iterator<p0.a> it2 = this.f6968h.f7161c.iterator();
        while (it2.hasNext()) {
            Fragment fragment = it2.next().f7179b;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator<y0> it3 = x(new ArrayList<>(Collections.singletonList(this.f6968h)), 0, 1).iterator();
        while (it3.hasNext()) {
            it3.next().f();
        }
        Iterator<p0.a> it4 = this.f6968h.f7161c.iterator();
        while (it4.hasNext()) {
            Fragment fragment2 = it4.next().f7179b;
            if (fragment2 != null && fragment2.mContainer == null) {
                y(fragment2).m();
            }
        }
        this.f6968h = null;
        F1();
        if (M0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f6970j.getIsEnabled() + " for  FragmentManager " + this);
        }
    }

    void J(boolean z11, boolean z12) {
        if (z12 && (this.f6984x instanceof androidx.core.app.q)) {
            D1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z11);
                if (z12) {
                    fragment.mChildFragmentManager.J(z11, true);
                }
            }
        }
    }

    void J0(@NonNull Fragment fragment) {
        if (M0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        A1(fragment);
    }

    void K(@NonNull Fragment fragment) {
        Iterator<l0> it = this.f6977q.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    void K0(@NonNull Fragment fragment) {
        if (fragment.mAdded && N0(fragment)) {
            this.J = true;
        }
    }

    void L() {
        for (Fragment fragment : this.f6963c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.L();
            }
        }
    }

    public boolean L0() {
        return this.M;
    }

    boolean M(@NonNull MenuItem menuItem) {
        if (this.f6983w < 1) {
            return false;
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void N(@NonNull Menu menu) {
        if (this.f6983w < 1) {
            return;
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void P() {
        V(5);
    }

    boolean P0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void Q(boolean z11, boolean z12) {
        if (z12 && (this.f6984x instanceof androidx.core.app.r)) {
            D1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z11);
                if (z12) {
                    fragment.mChildFragmentManager.Q(z11, true);
                }
            }
        }
    }

    boolean Q0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    boolean R(@NonNull Menu menu) {
        boolean z11 = false;
        if (this.f6983w < 1) {
            return false;
        }
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null && Q0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z11 = true;
            }
        }
        return z11;
    }

    boolean R0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.D0()) && R0(fragmentManager.f6986z);
    }

    void S() {
        F1();
        O(this.A);
    }

    boolean S0(int i11) {
        return this.f6983w >= i11;
    }

    void T() {
        this.K = false;
        this.L = false;
        this.R.F(false);
        V(7);
    }

    public boolean T0() {
        return this.K || this.L;
    }

    void U() {
        this.K = false;
        this.L = false;
        this.R.F(false);
        V(5);
    }

    void U0(@NonNull Fragment fragment, @NonNull String[] strArr, int i11) {
        if (this.H == null) {
            this.f6984x.l(fragment, strArr, i11);
            return;
        }
        this.I.addLast(new l(fragment.mWho, i11));
        this.H.a(strArr);
    }

    void V0(@NonNull Fragment fragment, @NonNull Intent intent, int i11, Bundle bundle) {
        if (this.F == null) {
            this.f6984x.n(fragment, intent, i11, bundle);
            return;
        }
        this.I.addLast(new l(fragment.mWho, i11));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.F.a(intent);
    }

    void W() {
        this.L = true;
        this.R.F(true);
        V(4);
    }

    void W0(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i11, Intent intent, int i12, int i13, int i14, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.G == null) {
            this.f6984x.o(fragment, intentSender, i11, intent, i12, i13, i14, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (M0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        f0.e eVarA = new e.a(intentSender).b(intent).c(i13, i12).a();
        this.I.addLast(new l(fragment.mWho, i11));
        if (M0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.G.a(eVarA);
    }

    void X() {
        V(2);
    }

    void X0(int i11, boolean z11) {
        z<?> zVar;
        if (this.f6984x == null && i11 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z11 || i11 != this.f6983w) {
            this.f6983w = i11;
            this.f6963c.t();
            C1();
            if (this.J && (zVar = this.f6984x) != null && this.f6983w == 7) {
                zVar.p();
                this.J = false;
            }
        }
    }

    void Y0() {
        if (this.f6984x == null) {
            return;
        }
        this.K = false;
        this.L = false;
        this.R.F(false);
        for (Fragment fragment : this.f6963c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void Z(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f6963c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f6965e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = this.f6965e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.f6964d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size2; i12++) {
                androidx.fragment.app.a aVar = this.f6964d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f6971k.get());
        synchronized (this.f6961a) {
            try {
                int size3 = this.f6961a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size3; i13++) {
                        n nVar = this.f6961a.get(i13);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i13);
                        printWriter.print(": ");
                        printWriter.println(nVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f6984x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f6985y);
        if (this.f6986z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f6986z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f6983w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.K);
        printWriter.print(" mStopped=");
        printWriter.print(this.L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.M);
        if (this.J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.J);
        }
    }

    public final void Z0(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (n0 n0Var : this.f6963c.k()) {
            Fragment fragmentK = n0Var.k();
            if (fragmentK.mContainerId == fragmentContainerView.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = fragmentContainerView;
                n0Var.b();
                n0Var.m();
            }
        }
    }

    void a1(@NonNull n0 n0Var) {
        Fragment fragmentK = n0Var.k();
        if (fragmentK.mDeferStart) {
            if (this.f6962b) {
                this.N = true;
            } else {
                fragmentK.mDeferStart = false;
                n0Var.m();
            }
        }
    }

    void b0(@NonNull n nVar, boolean z11) {
        if (!z11) {
            if (this.f6984x == null) {
                if (!this.M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            t();
        }
        synchronized (this.f6961a) {
            try {
                if (this.f6984x == null) {
                    if (!z11) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f6961a.add(nVar);
                    w1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b1() {
        b0(new o(null, -1, 0), false);
    }

    void c1(int i11, int i12, boolean z11) {
        if (i11 >= 0) {
            b0(new o(null, i11, i12), z11);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i11);
    }

    boolean d0(boolean z11) {
        androidx.fragment.app.a aVar;
        c0(z11);
        boolean z12 = false;
        if (!this.f6969i && (aVar = this.f6968h) != null) {
            aVar.f7009u = false;
            aVar.v();
            if (M0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f6968h + " as part of execPendingActions for actions " + this.f6961a);
            }
            this.f6968h.w(false, false);
            this.f6961a.add(0, this.f6968h);
            Iterator<p0.a> it = this.f6968h.f7161c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f7179b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f6968h = null;
        }
        while (q0(this.O, this.P)) {
            z12 = true;
            this.f6962b = true;
            try {
                m1(this.O, this.P);
            } finally {
                u();
            }
        }
        F1();
        Y();
        this.f6963c.b();
        return z12;
    }

    public void d1(String str, int i11) {
        b0(new o(str, -1, i11), false);
    }

    void e0(@NonNull n nVar, boolean z11) {
        if (z11 && (this.f6984x == null || this.M)) {
            return;
        }
        c0(z11);
        androidx.fragment.app.a aVar = this.f6968h;
        boolean z12 = false;
        if (aVar != null) {
            aVar.f7009u = false;
            aVar.v();
            if (M0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f6968h + " as part of execSingleAction for action " + nVar);
            }
            this.f6968h.w(false, false);
            boolean zA = this.f6968h.a(this.O, this.P);
            Iterator<p0.a> it = this.f6968h.f7161c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f7179b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f6968h = null;
            z12 = zA;
        }
        boolean zA2 = nVar.a(this.O, this.P);
        if (z12 || zA2) {
            this.f6962b = true;
            try {
                m1(this.O, this.P);
            } finally {
                u();
            }
        }
        F1();
        Y();
        this.f6963c.b();
    }

    public boolean e1() {
        return g1(null, -1, 0);
    }

    public boolean f1(int i11, int i12) {
        if (i11 >= 0) {
            return g1(null, i11, i12);
        }
        throw new IllegalArgumentException("Bad id: " + i11);
    }

    public Fragment findFragmentById(int i11) {
        return this.f6963c.g(i11);
    }

    public Fragment findFragmentByTag(String str) {
        return this.f6963c.h(str);
    }

    public boolean h0() {
        boolean zD0 = d0(true);
        o0();
        return zD0;
    }

    boolean h1(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, String str, int i11, int i12) {
        int iJ0 = j0(str, i11, (i12 & 1) != 0);
        if (iJ0 < 0) {
            return false;
        }
        for (int size = this.f6964d.size() - 1; size >= iJ0; size--) {
            arrayList.add(this.f6964d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void i(androidx.fragment.app.a aVar) {
        this.f6964d.add(aVar);
    }

    Fragment i0(@NonNull String str) {
        return this.f6963c.f(str);
    }

    boolean i1(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (M0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f6961a);
        }
        if (this.f6964d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f6964d;
        androidx.fragment.app.a aVar = arrayList3.get(arrayList3.size() - 1);
        this.f6968h = aVar;
        Iterator<p0.a> it = aVar.f7161c.iterator();
        while (it.hasNext()) {
            Fragment fragment = it.next().f7179b;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return h1(arrayList, arrayList2, null, -1, 0);
    }

    n0 j(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            c8.b.f(fragment, str);
        }
        if (M0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        n0 n0VarY = y(fragment);
        fragment.mFragmentManager = this;
        this.f6963c.r(n0VarY);
        if (!fragment.mDetached) {
            this.f6963c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (N0(fragment)) {
                this.J = true;
            }
        }
        return n0VarY;
    }

    void j1() {
        b0(new p(), false);
    }

    public void k(@NonNull l0 l0Var) {
        this.f6977q.add(l0Var);
    }

    public void k1(@NonNull k kVar, boolean z11) {
        this.f6976p.o(kVar, z11);
    }

    public void l(@NonNull m mVar) {
        this.f6975o.add(mVar);
    }

    Fragment l0(@NonNull String str) {
        return this.f6963c.i(str);
    }

    void l1(@NonNull Fragment fragment) {
        if (M0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f6963c.u(fragment);
        if (N0(fragment)) {
            this.J = true;
        }
        fragment.mRemoving = true;
        A1(fragment);
    }

    void m(@NonNull Fragment fragment) {
        this.R.t(fragment);
    }

    int n() {
        return this.f6971k.getAndIncrement();
    }

    void n1(@NonNull Fragment fragment) {
        this.R.E(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void o(@NonNull z<?> zVar, @NonNull w wVar, Fragment fragment) {
        String str;
        if (this.f6984x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f6984x = zVar;
        this.f6985y = wVar;
        this.f6986z = fragment;
        if (fragment != null) {
            k(new g(fragment));
        } else if (zVar instanceof l0) {
            k((l0) zVar);
        }
        if (this.f6986z != null) {
            F1();
        }
        if (zVar instanceof androidx.view.e0) {
            androidx.view.e0 e0Var = (androidx.view.e0) zVar;
            OnBackPressedDispatcher onBackPressedDispatcher = e0Var.getOnBackPressedDispatcher();
            this.f6967g = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = e0Var;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.i(lifecycleOwner, this.f6970j);
        }
        if (fragment != null) {
            this.R = fragment.mFragmentManager.t0(fragment);
        } else if (zVar instanceof g1) {
            this.R = k0.A(((g1) zVar).getViewModelStore());
        } else {
            this.R = new k0(false);
        }
        this.R.F(T0());
        this.f6963c.A(this.R);
        Object obj = this.f6984x;
        if ((obj instanceof ba.h) && fragment == null) {
            SavedStateRegistry savedStateRegistry = ((ba.h) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new SavedStateRegistry.b() { // from class: androidx.fragment.app.g0
                @Override // androidx.savedstate.SavedStateRegistry.b
                public final Bundle a() {
                    return this.f7093a.t1();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                r1(bundleA);
            }
        }
        Object obj2 = this.f6984x;
        if (obj2 instanceof f0.d) {
            ActivityResultRegistry activityResultRegistry = ((f0.d) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.F = activityResultRegistry.l(str2 + "StartActivityForResult", new g0.a(), new h());
            this.G = activityResultRegistry.l(str2 + "StartIntentSenderForResult", new j(), new i());
            this.H = activityResultRegistry.l(str2 + "RequestPermissions", new androidx.view.result.contract.a(), new a());
        }
        Object obj3 = this.f6984x;
        if (obj3 instanceof b7.b) {
            ((b7.b) obj3).addOnConfigurationChangedListener(this.f6978r);
        }
        Object obj4 = this.f6984x;
        if (obj4 instanceof b7.c) {
            ((b7.c) obj4).addOnTrimMemoryListener(this.f6979s);
        }
        Object obj5 = this.f6984x;
        if (obj5 instanceof androidx.core.app.q) {
            ((androidx.core.app.q) obj5).addOnMultiWindowModeChangedListener(this.f6980t);
        }
        Object obj6 = this.f6984x;
        if (obj6 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj6).addOnPictureInPictureModeChangedListener(this.f6981u);
        }
        Object obj7 = this.f6984x;
        if ((obj7 instanceof androidx.core.view.q) && fragment == null) {
            ((androidx.core.view.q) obj7).addMenuProvider(this.f6982v);
        }
    }

    void p(@NonNull Fragment fragment) {
        if (M0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f6963c.a(fragment);
            if (M0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (N0(fragment)) {
                this.J = true;
            }
        }
    }

    Set<Fragment> p0(@NonNull androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < aVar.f7161c.size(); i11++) {
            Fragment fragment = aVar.f7161c.get(i11).f7179b;
            if (fragment != null && aVar.f7167i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public void p1(@NonNull String str) {
        b0(new q(str), false);
    }

    @NonNull
    public p0 q() {
        return new androidx.fragment.app.a(this);
    }

    boolean q1(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        boolean z11;
        androidx.fragment.app.c cVarRemove = this.f6972l.remove(str);
        if (cVarRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (androidx.fragment.app.a aVar : arrayList) {
            if (aVar.f7011w) {
                Iterator<p0.a> it = aVar.f7161c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f7179b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<androidx.fragment.app.a> it2 = cVarRemove.a(this, map).iterator();
        while (true) {
            while (it2.hasNext()) {
                z11 = it2.next().a(arrayList, arrayList2) || z11;
            }
            return z11;
        }
    }

    void r() {
        if (M0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f6968h);
        }
        androidx.fragment.app.a aVar = this.f6968h;
        if (aVar != null) {
            aVar.f7009u = false;
            aVar.v();
            this.f6968h.q(true, new Runnable() { // from class: androidx.fragment.app.h0
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.c(this.f7096a);
                }
            });
            this.f6968h.h();
            this.f6969i = true;
            h0();
            this.f6969i = false;
            this.f6968h = null;
        }
    }

    @NonNull
    List<Fragment> r0() {
        return this.f6963c.l();
    }

    void r1(Parcelable parcelable) {
        n0 n0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f6984x.getContext().getClassLoader());
                this.f6973m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f6984x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f6963c.x(map);
        j0 j0Var = (j0) bundle3.getParcelable("state");
        if (j0Var == null) {
            return;
        }
        this.f6963c.v();
        Iterator<String> it = j0Var.f7102a.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f6963c.B(it.next(), null);
            if (bundleB != null) {
                Fragment fragmentY = this.R.y(((m0) bundleB.getParcelable("state")).f7125b);
                if (fragmentY != null) {
                    if (M0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentY);
                    }
                    n0Var = new n0(this.f6976p, this.f6963c, fragmentY, bundleB);
                } else {
                    n0Var = new n0(this.f6976p, this.f6963c, this.f6984x.getContext().getClassLoader(), w0(), bundleB);
                }
                Fragment fragmentK = n0Var.k();
                fragmentK.mSavedFragmentState = bundleB;
                fragmentK.mFragmentManager = this;
                if (M0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.mWho + "): " + fragmentK);
                }
                n0Var.o(this.f6984x.getContext().getClassLoader());
                this.f6963c.r(n0Var);
                n0Var.s(this.f6983w);
            }
        }
        for (Fragment fragment : this.R.B()) {
            if (!this.f6963c.c(fragment.mWho)) {
                if (M0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + j0Var.f7102a);
                }
                this.R.E(fragment);
                fragment.mFragmentManager = this;
                n0 n0Var2 = new n0(this.f6976p, this.f6963c, fragment);
                n0Var2.s(1);
                n0Var2.m();
                fragment.mRemoving = true;
                n0Var2.m();
            }
        }
        this.f6963c.w(j0Var.f7103b);
        if (j0Var.f7104c != null) {
            this.f6964d = new ArrayList<>(j0Var.f7104c.length);
            int i11 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = j0Var.f7104c;
                if (i11 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarE = bVarArr[i11].e(this);
                if (M0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i11 + " (index " + aVarE.f7010v + "): " + aVarE);
                    PrintWriter printWriter = new PrintWriter(new v0("FragmentManager"));
                    aVarE.y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f6964d.add(aVarE);
                i11++;
            }
        } else {
            this.f6964d = new ArrayList<>();
        }
        this.f6971k.set(j0Var.f7105d);
        String str3 = j0Var.f7106e;
        if (str3 != null) {
            Fragment fragmentI0 = i0(str3);
            this.A = fragmentI0;
            O(fragmentI0);
        }
        ArrayList<String> arrayList = j0Var.f7107f;
        if (arrayList != null) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                this.f6972l.put(arrayList.get(i12), j0Var.f7108g.get(i12));
            }
        }
        this.I = new ArrayDeque<>(j0Var.f7109h);
    }

    boolean s() {
        boolean zN0 = false;
        for (Fragment fragment : this.f6963c.l()) {
            if (fragment != null) {
                zN0 = N0(fragment);
            }
            if (zN0) {
                return true;
            }
        }
        return false;
    }

    public int s0() {
        return this.f6964d.size() + (this.f6968h != null ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public Bundle t1() {
        androidx.fragment.app.b[] bVarArr;
        Bundle bundle = new Bundle();
        o0();
        a0();
        d0(true);
        this.K = true;
        this.R.F(true);
        ArrayList<String> arrayListY = this.f6963c.y();
        HashMap<String, Bundle> mapM = this.f6963c.m();
        if (!mapM.isEmpty()) {
            ArrayList<String> arrayListZ = this.f6963c.z();
            int size = this.f6964d.size();
            if (size > 0) {
                bVarArr = new androidx.fragment.app.b[size];
                for (int i11 = 0; i11 < size; i11++) {
                    bVarArr[i11] = new androidx.fragment.app.b(this.f6964d.get(i11));
                    if (M0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i11 + ": " + this.f6964d.get(i11));
                    }
                }
            } else {
                bVarArr = null;
            }
            j0 j0Var = new j0();
            j0Var.f7102a = arrayListY;
            j0Var.f7103b = arrayListZ;
            j0Var.f7104c = bVarArr;
            j0Var.f7105d = this.f6971k.get();
            Fragment fragment = this.A;
            if (fragment != null) {
                j0Var.f7106e = fragment.mWho;
            }
            j0Var.f7107f.addAll(this.f6972l.keySet());
            j0Var.f7108g.addAll(this.f6972l.values());
            j0Var.f7109h = new ArrayList<>(this.I);
            bundle.putParcelable("state", j0Var);
            for (String str : this.f6973m.keySet()) {
                bundle.putBundle("result_" + str, this.f6973m.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM.get(str2));
            }
        } else if (M0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f6986z;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f6986z)));
            sb2.append("}");
        } else {
            z<?> zVar = this.f6984x;
            if (zVar != null) {
                sb2.append(zVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f6984x)));
                sb2.append("}");
            } else {
                sb2.append(Address.ADDRESS_NULL_PLACEHOLDER);
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    @NonNull
    w u0() {
        return this.f6985y;
    }

    public void u1(@NonNull String str) {
        b0(new r(str), false);
    }

    boolean v1(@NonNull ArrayList<androidx.fragment.app.a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        int i11;
        int iJ0 = j0(str, -1, true);
        if (iJ0 < 0) {
            return false;
        }
        for (int i12 = iJ0; i12 < this.f6964d.size(); i12++) {
            androidx.fragment.app.a aVar = this.f6964d.get(i12);
            if (!aVar.f7176r) {
                D1(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i13 = iJ0; i13 < this.f6964d.size(); i13++) {
            androidx.fragment.app.a aVar2 = this.f6964d.get(i13);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (p0.a aVar3 : aVar2.f7161c) {
                Fragment fragment = aVar3.f7179b;
                if (fragment != null) {
                    if (!aVar3.f7180c || (i11 = aVar3.f7178a) == 1 || i11 == 2 || i11 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i14 = aVar3.f7178a;
                    if (i14 == 1 || i14 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb2.append(" in ");
                sb2.append(aVar2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                D1(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("saveBackStack(\"");
                sb3.append(str);
                sb3.append("\") must not contain retained fragments. Found ");
                sb3.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb3.append("fragment ");
                sb3.append(fragment2);
                D1(new IllegalArgumentException(sb3.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.r0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.f6964d.size() - iJ0);
        for (int i15 = iJ0; i15 < this.f6964d.size(); i15++) {
            arrayList4.add(null);
        }
        androidx.fragment.app.c cVar = new androidx.fragment.app.c(arrayList3, arrayList4);
        for (int size = this.f6964d.size() - 1; size >= iJ0; size--) {
            androidx.fragment.app.a aVarRemove = this.f6964d.remove(size);
            androidx.fragment.app.a aVar4 = new androidx.fragment.app.a(aVarRemove);
            aVar4.v();
            arrayList4.set(size - iJ0, new androidx.fragment.app.b(aVar4));
            aVarRemove.f7011w = true;
            arrayList.add(aVarRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f6972l.put(str, cVar);
        return true;
    }

    @NonNull
    public y w0() {
        y yVar = this.B;
        if (yVar != null) {
            return yVar;
        }
        Fragment fragment = this.f6986z;
        return fragment != null ? fragment.mFragmentManager.w0() : this.C;
    }

    void w1() {
        synchronized (this.f6961a) {
            try {
                if (this.f6961a.size() == 1) {
                    this.f6984x.getHandler().removeCallbacks(this.T);
                    this.f6984x.getHandler().post(this.T);
                    F1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    Set<y0> x(@NonNull ArrayList<androidx.fragment.app.a> arrayList, int i11, int i12) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i11 < i12) {
            Iterator<p0.a> it = arrayList.get(i11).f7161c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f7179b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(y0.u(viewGroup, this));
                }
            }
            i11++;
        }
        return hashSet;
    }

    @NonNull
    o0 x0() {
        return this.f6963c;
    }

    void x1(@NonNull Fragment fragment, boolean z11) {
        ViewGroup viewGroupV0 = v0(fragment);
        if (viewGroupV0 == null || !(viewGroupV0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupV0).setDrawDisappearingViewsLast(!z11);
    }

    @NonNull
    n0 y(@NonNull Fragment fragment) {
        n0 n0VarN = this.f6963c.n(fragment.mWho);
        if (n0VarN != null) {
            return n0VarN;
        }
        n0 n0Var = new n0(this.f6976p, this.f6963c, fragment);
        n0Var.o(this.f6984x.getContext().getClassLoader());
        n0Var.s(this.f6983w);
        return n0Var;
    }

    @NonNull
    public List<Fragment> y0() {
        return this.f6963c.o();
    }

    void y1(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.equals(i0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void z(@NonNull Fragment fragment) {
        if (M0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (M0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f6963c.u(fragment);
            if (N0(fragment)) {
                this.J = true;
            }
            A1(fragment);
        }
    }

    @NonNull
    public z<?> z0() {
        return this.f6984x;
    }

    void z1(Fragment fragment) {
        if (fragment == null || (fragment.equals(i0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.A;
            this.A = fragment;
            O(fragment2);
            O(this.A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f6997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6998b;

        class a implements Parcelable.Creator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i11) {
                return new l[i11];
            }
        }

        l(@NonNull String str, int i11) {
            this.f6997a = str;
            this.f6998b = i11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f6997a);
            parcel.writeInt(this.f6998b);
        }

        l(@NonNull Parcel parcel) {
            this.f6997a = parcel.readString();
            this.f6998b = parcel.readInt();
        }
    }

    public interface m {
        void onBackStackChanged();

        default void d() {
        }

        default void a(@NonNull androidx.view.b bVar) {
        }

        default void b(@NonNull Fragment fragment, boolean z11) {
        }

        default void c(@NonNull Fragment fragment, boolean z11) {
        }
    }

    public static abstract class k {
        public void d(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void e(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void f(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void i(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void k(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void l(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void n(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        @Deprecated
        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void b(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void c(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void g(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void h(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, Bundle bundle) {
        }

        public void j(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void m(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, Bundle bundle) {
        }
    }
}
