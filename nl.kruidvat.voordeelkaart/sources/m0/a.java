package m0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements g7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f48889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f48890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f48891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f48892g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f48894i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f48896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f48897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f48898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f48899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f48900o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f48893h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f48895j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f48901p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f48902q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f48903r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f48904s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f48905t = 16;

    public a(Context context, int i11, int i12, int i13, int i14, CharSequence charSequence) {
        this.f48897l = context;
        this.f48886a = i12;
        this.f48887b = i11;
        this.f48888c = i14;
        this.f48889d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f48896k;
        if (drawable != null) {
            if (this.f48903r || this.f48904s) {
                Drawable drawableR = f7.a.r(drawable);
                this.f48896k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f48896k = drawableMutate;
                if (this.f48903r) {
                    f7.a.o(drawableMutate, this.f48901p);
                }
                if (this.f48904s) {
                    f7.a.p(this.f48896k, this.f48902q);
                }
            }
        }
    }

    @Override // g7.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // g7.b
    @NonNull
    public g7.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // g7.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public g7.b setActionView(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g7.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // g7.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g7.b setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // g7.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // g7.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f48895j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f48894i;
    }

    @Override // g7.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f48899n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f48887b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f48896k;
    }

    @Override // g7.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f48901p;
    }

    @Override // g7.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f48902q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f48891f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f48886a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // g7.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f48893h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f48892g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f48888c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f48889d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f48890e;
        return charSequence != null ? charSequence : this.f48889d;
    }

    @Override // g7.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f48900o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // g7.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f48905t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f48905t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f48905t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f48905t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        this.f48894i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        this.f48905t = (z11 ? 1 : 0) | (this.f48905t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        this.f48905t = (z11 ? 2 : 0) | (this.f48905t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        this.f48905t = (z11 ? 16 : 0) | (this.f48905t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f48896k = drawable;
        c();
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f48901p = colorStateList;
        this.f48903r = true;
        c();
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f48902q = mode;
        this.f48904s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f48891f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        this.f48892g = c11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f48898m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f48892g = c11;
        this.f48894i = Character.toLowerCase(c12);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f48889d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f48890e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        this.f48905t = (this.f48905t & 8) | (z11 ? 0 : 8);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c11, int i11) {
        this.f48894i = Character.toLowerCase(c11);
        this.f48895j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public g7.b setContentDescription(CharSequence charSequence) {
        this.f48899n = charSequence;
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c11, int i11) {
        this.f48892g = c11;
        this.f48893h = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        this.f48889d = this.f48897l.getResources().getString(i11);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public g7.b setTooltipText(CharSequence charSequence) {
        this.f48900o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        this.f48896k = b7.a.f(this.f48897l, i11);
        c();
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f48892g = c11;
        this.f48893h = KeyEvent.normalizeMetaState(i11);
        this.f48894i = Character.toLowerCase(c12);
        this.f48895j = KeyEvent.normalizeMetaState(i12);
        return this;
    }

    @Override // g7.b, android.view.MenuItem
    public void setShowAsAction(int i11) {
    }
}
