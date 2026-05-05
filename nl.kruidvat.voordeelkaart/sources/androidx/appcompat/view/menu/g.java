package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.k;
import androidx.core.view.b;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements g7.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f3094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f3095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f3096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f3097h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f3099j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f3101l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f3103n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f3104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f3105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f3106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f3107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f3108s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3115z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3098i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3100k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3102m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f3109t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f3110u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3111v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3112w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3113x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3114y = 16;
    private boolean D = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    class a implements b.InterfaceC0073b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0073b
        public void onActionProviderVisibilityChanged(boolean z11) {
            g gVar = g.this;
            gVar.f3103n.K(gVar);
        }
    }

    g(e eVar, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        this.f3103n = eVar;
        this.f3090a = i12;
        this.f3091b = i11;
        this.f3092c = i13;
        this.f3093d = i14;
        this.f3094e = charSequence;
        this.f3115z = i15;
    }

    private static void d(StringBuilder sb2, int i11, int i12, String str) {
        if ((i11 & i12) == i12) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f3113x && (this.f3111v || this.f3112w)) {
            drawable = f7.a.r(drawable).mutate();
            if (this.f3111v) {
                f7.a.o(drawable, this.f3109t);
            }
            if (this.f3112w) {
                f7.a.p(drawable, this.f3110u);
            }
            this.f3113x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f3103n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f3115z & 4) == 4;
    }

    @Override // g7.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // g7.b
    @NonNull
    public g7.b b(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f3103n.L(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    public void c() {
        this.f3103n.J(this);
    }

    @Override // g7.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f3115z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f3103n.f(this);
        }
        return false;
    }

    @Override // g7.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f3103n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f3093d;
    }

    char g() {
        return this.f3103n.H() ? this.f3099j : this.f3097h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // g7.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.A = viewD;
        return viewD;
    }

    @Override // g7.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f3100k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f3099j;
    }

    @Override // g7.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f3107r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f3091b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f3101l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f3102m == 0) {
            return null;
        }
        Drawable drawableB = i0.a.b(this.f3103n.u(), this.f3102m);
        this.f3102m = 0;
        this.f3101l = drawableB;
        return e(drawableB);
    }

    @Override // g7.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f3109t;
    }

    @Override // g7.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f3110u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f3096g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f3090a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // g7.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f3098i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f3097h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f3092c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f3104o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f3094e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3095f;
        return charSequence != null ? charSequence : this.f3094e;
    }

    @Override // g7.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f3108s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f3103n.u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f3103n.u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(h0.h.f33238m));
        }
        int i11 = this.f3103n.H() ? this.f3100k : this.f3098i;
        d(sb2, i11, WXMediaMessage.THUMB_LENGTH_LIMIT, resources.getString(h0.h.f33234i));
        d(sb2, i11, 4096, resources.getString(h0.h.f33230e));
        d(sb2, i11, 2, resources.getString(h0.h.f33229d));
        d(sb2, i11, 1, resources.getString(h0.h.f33235j));
        d(sb2, i11, 4, resources.getString(h0.h.f33237l));
        d(sb2, i11, 8, resources.getString(h0.h.f33233h));
        if (cG == '\b') {
            sb2.append(resources.getString(h0.h.f33231f));
        } else if (cG == '\n') {
            sb2.append(resources.getString(h0.h.f33232g));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(h0.h.f33236k));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f3104o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // g7.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f3114y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f3114y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f3114y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.g()) ? (this.f3114y & 8) == 0 : (this.f3114y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f3115z & 8) != 0) {
            if (this.A == null && (bVar = this.B) != null) {
                this.A = bVar.d(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f3106q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f3103n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f3105p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f3096g != null) {
            try {
                this.f3103n.u().startActivity(this.f3096g);
                return true;
            } catch (ActivityNotFoundException e11) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e11);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f3114y & 32) == 32;
    }

    public boolean m() {
        return (this.f3114y & 4) != 0;
    }

    public boolean n() {
        return (this.f3115z & 1) == 1;
    }

    public boolean o() {
        return (this.f3115z & 2) == 2;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g7.b setActionView(int i11) {
        Context contextU = this.f3103n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i11, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public g7.b setActionView(View view) {
        int i11;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i11 = this.f3090a) > 0) {
            view.setId(i11);
        }
        this.f3103n.J(this);
        return this;
    }

    public void r(boolean z11) {
        this.D = z11;
        this.f3103n.L(false);
    }

    void s(boolean z11) {
        int i11 = this.f3114y;
        int i12 = (z11 ? 2 : 0) | (i11 & (-3));
        this.f3114y = i12;
        if (i11 != i12) {
            this.f3103n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        if (this.f3099j == c11) {
            return this;
        }
        this.f3099j = Character.toLowerCase(c11);
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        int i11 = this.f3114y;
        int i12 = (z11 ? 1 : 0) | (i11 & (-2));
        this.f3114y = i12;
        if (i11 != i12) {
            this.f3103n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        if ((this.f3114y & 4) != 0) {
            this.f3103n.U(this);
            return this;
        }
        s(z11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        if (z11) {
            this.f3114y |= 16;
        } else {
            this.f3114y &= -17;
        }
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f3102m = 0;
        this.f3101l = drawable;
        this.f3113x = true;
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f3109t = colorStateList;
        this.f3111v = true;
        this.f3113x = true;
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3110u = mode;
        this.f3112w = true;
        this.f3113x = true;
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f3096g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        if (this.f3097h == c11) {
            return this;
        }
        this.f3097h = c11;
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3106q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f3097h = c11;
        this.f3099j = Character.toLowerCase(c12);
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    public void setShowAsAction(int i11) {
        int i12 = i11 & 3;
        if (i12 != 0 && i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f3115z = i11;
        this.f3103n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3094e = charSequence;
        this.f3103n.L(false);
        m mVar = this.f3104o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3095f = charSequence;
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        if (y(z11)) {
            this.f3103n.K(this);
        }
        return this;
    }

    public void t(boolean z11) {
        this.f3114y = (z11 ? 4 : 0) | (this.f3114y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f3094e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z11) {
        if (z11) {
            this.f3114y |= 32;
        } else {
            this.f3114y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public g7.b setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    public void x(m mVar) {
        this.f3104o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z11) {
        int i11 = this.f3114y;
        int i12 = (z11 ? 0 : 8) | (i11 & (-9));
        this.f3114y = i12;
        return i11 != i12;
    }

    public boolean z() {
        return this.f3103n.A();
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public g7.b setContentDescription(CharSequence charSequence) {
        this.f3107r = charSequence;
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public g7.b setTooltipText(CharSequence charSequence) {
        this.f3108s = charSequence;
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c11, int i11) {
        if (this.f3099j == c11 && this.f3100k == i11) {
            return this;
        }
        this.f3099j = Character.toLowerCase(c11);
        this.f3100k = KeyEvent.normalizeMetaState(i11);
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c11, int i11) {
        if (this.f3097h == c11 && this.f3098i == i11) {
            return this;
        }
        this.f3097h = c11;
        this.f3098i = KeyEvent.normalizeMetaState(i11);
        this.f3103n.L(false);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f3097h = c11;
        this.f3098i = KeyEvent.normalizeMetaState(i11);
        this.f3099j = Character.toLowerCase(c12);
        this.f3100k = KeyEvent.normalizeMetaState(i12);
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        this.f3101l = null;
        this.f3102m = i11;
        this.f3113x = true;
        this.f3103n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        return setTitle(this.f3103n.u().getString(i11));
    }
}
