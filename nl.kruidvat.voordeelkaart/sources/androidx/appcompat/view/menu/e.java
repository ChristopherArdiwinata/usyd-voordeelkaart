package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements g7.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f3061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f3064e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f3072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f3073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f3074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f3075p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f3083x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3085z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3071l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3076q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3077r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f3078s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3079t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f3080u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList<g> f3081v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<j>> f3082w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3084y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<g> f3065f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<g> f3066g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3067h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<g> f3068i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<g> f3069j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3070k = true;

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface a {
        boolean a(@NonNull e eVar, @NonNull MenuItem menuItem);

        void b(@NonNull e eVar);
    }

    /* JADX INFO: compiled from: MenuBuilder.java */
    public interface b {
        boolean b(g gVar);
    }

    public e(Context context) {
        this.f3060a = context;
        this.f3061b = context.getResources();
        c0(true);
    }

    private static int B(int i11) {
        int i12 = ((-65536) & i11) >> 16;
        if (i12 >= 0) {
            int[] iArr = A;
            if (i12 < iArr.length) {
                return (i11 & 65535) | (iArr[i12] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i11, boolean z11) {
        if (i11 < 0 || i11 >= this.f3065f.size()) {
            return;
        }
        this.f3065f.remove(i11);
        if (z11) {
            L(true);
        }
    }

    private void X(int i11, CharSequence charSequence, int i12, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.f3075p = view;
            this.f3073n = null;
            this.f3074o = null;
        } else {
            if (i11 > 0) {
                this.f3073n = resourcesC.getText(i11);
            } else if (charSequence != null) {
                this.f3073n = charSequence;
            }
            if (i12 > 0) {
                this.f3074o = b7.a.f(u(), i12);
            } else if (drawable != null) {
                this.f3074o = drawable;
            }
            this.f3075p = null;
        }
        L(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f3061b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f3060a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f3060a
            boolean r3 = androidx.core.view.p0.l(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f3063d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.c0(boolean):void");
    }

    private g g(int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        return new g(this, i11, i12, i13, i14, charSequence, i15);
    }

    private void i(boolean z11) {
        if (this.f3082w.isEmpty()) {
            return;
        }
        e0();
        for (WeakReference<j> weakReference : this.f3082w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f3082w.remove(weakReference);
            } else {
                jVar.f(z11);
            }
        }
        d0();
    }

    private boolean j(m mVar, j jVar) {
        if (this.f3082w.isEmpty()) {
            return false;
        }
        boolean zE = jVar != null ? jVar.e(mVar) : false;
        for (WeakReference<j> weakReference : this.f3082w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null) {
                this.f3082w.remove(weakReference);
            } else if (!zE) {
                zE = jVar2.e(mVar);
            }
        }
        return zE;
    }

    private static int n(ArrayList<g> arrayList, int i11) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i11) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f3079t;
    }

    Resources C() {
        return this.f3061b;
    }

    @NonNull
    public ArrayList<g> E() {
        if (!this.f3067h) {
            return this.f3066g;
        }
        this.f3066g.clear();
        int size = this.f3065f.size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f3065f.get(i11);
            if (gVar.isVisible()) {
                this.f3066g.add(gVar);
            }
        }
        this.f3067h = false;
        this.f3070k = true;
        return this.f3066g;
    }

    public boolean F() {
        return !this.f3076q;
    }

    public boolean G() {
        return this.f3084y;
    }

    boolean H() {
        return this.f3062c;
    }

    public boolean I() {
        return this.f3063d;
    }

    void J(g gVar) {
        this.f3070k = true;
        L(true);
    }

    void K(g gVar) {
        this.f3067h = true;
        L(true);
    }

    public void L(boolean z11) {
        if (this.f3076q) {
            this.f3077r = true;
            if (z11) {
                this.f3078s = true;
                return;
            }
            return;
        }
        if (z11) {
            this.f3067h = true;
            this.f3070k = true;
        }
        i(z11);
    }

    public boolean M(MenuItem menuItem, int i11) {
        return N(menuItem, null, i11);
    }

    public boolean N(MenuItem menuItem, j jVar, int i11) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean zK = gVar.k();
        androidx.core.view.b bVarA = gVar.a();
        boolean z11 = bVarA != null && bVarA.a();
        if (gVar.j()) {
            boolean zExpandActionView = gVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!gVar.hasSubMenu() && !z11) {
            if ((i11 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i11 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new m(u(), this, gVar));
        }
        m mVar = (m) gVar.getSubMenu();
        if (z11) {
            bVarA.f(mVar);
        }
        boolean zJ = j(mVar, jVar) | zK;
        if (!zJ) {
            e(true);
        }
        return zJ;
    }

    public void P(j jVar) {
        for (WeakReference<j> weakReference : this.f3082w) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f3082w.remove(weakReference);
            }
        }
    }

    public void Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        int i12 = bundle.getInt("android:menu:expandedactionview");
        if (i12 <= 0 || (menuItemFindItem = findItem(i12)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(a aVar) {
        this.f3064e = aVar;
    }

    public e T(int i11) {
        this.f3071l = i11;
        return this;
    }

    void U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f3065f.size();
        e0();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = this.f3065f.get(i11);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        d0();
    }

    protected e V(int i11) {
        X(0, null, i11, null, null);
        return this;
    }

    protected e W(Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    protected e Y(int i11) {
        X(i11, null, 0, null, null);
        return this;
    }

    protected e Z(CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected MenuItem a(int i11, int i12, int i13, CharSequence charSequence) {
        int iB = B(i13);
        g gVarG = g(i11, i12, i13, iB, charSequence, this.f3071l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f3072m;
        if (contextMenuInfo != null) {
            gVarG.v(contextMenuInfo);
        }
        ArrayList<g> arrayList = this.f3065f;
        arrayList.add(n(arrayList, iB), gVarG);
        L(true);
        return gVarG;
    }

    protected e a0(View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        int i15;
        PackageManager packageManager = this.f3060a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i14 & 1) == 0) {
            removeGroup(i11);
        }
        for (int i16 = 0; i16 < size; i16++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i17 < 0 ? intent : intentArr[i17]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i11, i12, i13, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.f3060a);
    }

    public void b0(boolean z11) {
        this.f3085z = z11;
    }

    public void c(j jVar, Context context) {
        this.f3082w.add(new WeakReference<>(jVar));
        jVar.i(context, this);
        this.f3070k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f3083x;
        if (gVar != null) {
            f(gVar);
        }
        this.f3065f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f3074o = null;
        this.f3073n = null;
        this.f3075p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f3064e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f3076q = false;
        if (this.f3077r) {
            this.f3077r = false;
            L(this.f3078s);
        }
    }

    public final void e(boolean z11) {
        if (this.f3080u) {
            return;
        }
        this.f3080u = true;
        for (WeakReference<j> weakReference : this.f3082w) {
            j jVar = weakReference.get();
            if (jVar == null) {
                this.f3082w.remove(weakReference);
            } else {
                jVar.b(this, z11);
            }
        }
        this.f3080u = false;
    }

    public void e0() {
        if (this.f3076q) {
            return;
        }
        this.f3076q = true;
        this.f3077r = false;
        this.f3078s = false;
    }

    public boolean f(g gVar) {
        boolean zH = false;
        if (!this.f3082w.isEmpty() && this.f3083x == gVar) {
            e0();
            for (WeakReference<j> weakReference : this.f3082w) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zH = jVar.h(this, gVar);
                    if (zH) {
                        break;
                    }
                } else {
                    this.f3082w.remove(weakReference);
                }
            }
            d0();
            if (zH) {
                this.f3083x = null;
            }
        }
        return zH;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i11) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = this.f3065f.get(i12);
            if (gVar.getItemId() == i11) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.getSubMenu().findItem(i11)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i11) {
        return this.f3065f.get(i11);
    }

    boolean h(@NonNull e eVar, @NonNull MenuItem menuItem) {
        a aVar = this.f3064e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f3085z) {
            return true;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f3065f.get(i11).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return p(i11, keyEvent) != null;
    }

    public boolean k(g gVar) {
        boolean zC = false;
        if (this.f3082w.isEmpty()) {
            return false;
        }
        e0();
        for (WeakReference<j> weakReference : this.f3082w) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zC = jVar.c(this, gVar);
                if (zC) {
                    break;
                }
            } else {
                this.f3082w.remove(weakReference);
            }
        }
        d0();
        if (zC) {
            this.f3083x = gVar;
        }
        return zC;
    }

    public int l(int i11) {
        return m(i11, 0);
    }

    public int m(int i11, int i12) {
        int size = size();
        if (i12 < 0) {
            i12 = 0;
        }
        while (i12 < size) {
            if (this.f3065f.get(i12).getGroupId() == i11) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    public int o(int i11) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            if (this.f3065f.get(i12).getItemId() == i11) {
                return i12;
            }
        }
        return -1;
    }

    g p(int i11, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.f3081v;
        arrayList.clear();
        q(arrayList, i11, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zH = H();
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = arrayList.get(i12);
            char alphabeticShortcut = zH ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zH && alphabeticShortcut == '\b' && i11 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i11, int i12) {
        return M(findItem(i11), i12);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        g gVarP = p(i11, keyEvent);
        boolean zM = gVarP != null ? M(gVarP, i12) : false;
        if ((i12 & 2) != 0) {
            e(true);
        }
        return zM;
    }

    void q(List<g> list, int i11, KeyEvent keyEvent) {
        boolean zH = H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i11 == 67) {
            int size = this.f3065f.size();
            for (int i12 = 0; i12 < size; i12++) {
                g gVar = this.f3065f.get(i12);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).q(list, i11, keyEvent);
                }
                char alphabeticShortcut = zH ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zH ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zH && alphabeticShortcut == '\b' && i11 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<g> arrayListE = E();
        if (this.f3070k) {
            boolean zG = false;
            for (WeakReference<j> weakReference : this.f3082w) {
                j jVar = weakReference.get();
                if (jVar == null) {
                    this.f3082w.remove(weakReference);
                } else {
                    zG |= jVar.g();
                }
            }
            if (zG) {
                this.f3068i.clear();
                this.f3069j.clear();
                int size = arrayListE.size();
                for (int i11 = 0; i11 < size; i11++) {
                    g gVar = arrayListE.get(i11);
                    if (gVar.l()) {
                        this.f3068i.add(gVar);
                    } else {
                        this.f3069j.add(gVar);
                    }
                }
            } else {
                this.f3068i.clear();
                this.f3069j.clear();
                this.f3069j.addAll(E());
            }
            this.f3070k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i11) {
        int iL = l(i11);
        if (iL >= 0) {
            int size = this.f3065f.size() - iL;
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= size || this.f3065f.get(iL).getGroupId() != i11) {
                    break;
                }
                O(iL, false);
                i12 = i13;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i11) {
        O(o(i11), true);
    }

    public ArrayList<g> s() {
        r();
        return this.f3068i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i11, boolean z11, boolean z12) {
        int size = this.f3065f.size();
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = this.f3065f.get(i12);
            if (gVar.getGroupId() == i11) {
                gVar.t(z12);
                gVar.setCheckable(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z11) {
        this.f3084y = z11;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i11, boolean z11) {
        int size = this.f3065f.size();
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = this.f3065f.get(i12);
            if (gVar.getGroupId() == i11) {
                gVar.setEnabled(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i11, boolean z11) {
        int size = this.f3065f.size();
        boolean z12 = false;
        for (int i12 = 0; i12 < size; i12++) {
            g gVar = this.f3065f.get(i12);
            if (gVar.getGroupId() == i11 && gVar.y(z11)) {
                z12 = true;
            }
        }
        if (z12) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z11) {
        this.f3062c = z11;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f3065f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f3060a;
    }

    public g v() {
        return this.f3083x;
    }

    public Drawable w() {
        return this.f3074o;
    }

    public CharSequence x() {
        return this.f3073n;
    }

    public View y() {
        return this.f3075p;
    }

    public ArrayList<g> z() {
        r();
        return this.f3069j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11) {
        return a(0, 0, 0, this.f3061b.getString(i11));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11) {
        return addSubMenu(0, 0, 0, this.f3061b.getString(i11));
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return a(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        g gVar = (g) a(i11, i12, i13, charSequence);
        m mVar = new m(this.f3060a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, int i14) {
        return a(i11, i12, i13, this.f3061b.getString(i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return addSubMenu(i11, i12, i13, this.f3061b.getString(i14));
    }

    public e D() {
        return this;
    }
}
