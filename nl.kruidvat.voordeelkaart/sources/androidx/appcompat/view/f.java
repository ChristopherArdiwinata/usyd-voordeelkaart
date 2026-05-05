package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.s0;
import androidx.core.view.u;
import h0.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f2927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f2928f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f2929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f2930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f2931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f2932d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f2933c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f2934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f2935b;

        public a(Object obj, String str) {
            this.f2934a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f2935b = cls.getMethod(str, f2933c);
            } catch (Exception e11) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e11);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f2935b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f2935b.invoke(this.f2934a, menuItem)).booleanValue();
                }
                this.f2935b.invoke(this.f2934a, menuItem);
                return true;
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f2936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2939d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2940e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2941f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f2942g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2943h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f2944i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f2945j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f2946k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f2947l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f2948m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f2949n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f2950o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f2951p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f2952q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f2953r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f2954s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f2955t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f2956u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f2957v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f2958w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f2959x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f2960y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f2961z;

        public b(Menu menu) {
            this.f2936a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f2931c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e11) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e11);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z11 = false;
            menuItem.setChecked(this.f2954s).setVisible(this.f2955t).setEnabled(this.f2956u).setCheckable(this.f2953r >= 1).setTitleCondensed(this.f2947l).setIcon(this.f2948m);
            int i11 = this.f2957v;
            if (i11 >= 0) {
                menuItem.setShowAsAction(i11);
            }
            if (this.f2961z != null) {
                if (f.this.f2931c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(f.this.b(), this.f2961z));
            }
            if (this.f2953r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof m0.c) {
                    ((m0.c) menuItem).h(true);
                }
            }
            String str = this.f2959x;
            if (str != null) {
                menuItem.setActionView((View) e(str, f.f2927e, f.this.f2929a));
                z11 = true;
            }
            int i12 = this.f2958w;
            if (i12 > 0) {
                if (z11) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i12);
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                u.a(menuItem, bVar);
            }
            u.c(menuItem, this.B);
            u.g(menuItem, this.C);
            u.b(menuItem, this.f2949n, this.f2950o);
            u.f(menuItem, this.f2951p, this.f2952q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                u.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                u.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f2943h = true;
            i(this.f2936a.add(this.f2937b, this.f2944i, this.f2945j, this.f2946k));
        }

        public SubMenu b() {
            this.f2943h = true;
            SubMenu subMenuAddSubMenu = this.f2936a.addSubMenu(this.f2937b, this.f2944i, this.f2945j, this.f2946k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f2943h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = f.this.f2931c.obtainStyledAttributes(attributeSet, j.f33365w1);
            this.f2937b = typedArrayObtainStyledAttributes.getResourceId(j.f33375y1, 0);
            this.f2938c = typedArrayObtainStyledAttributes.getInt(j.A1, 0);
            this.f2939d = typedArrayObtainStyledAttributes.getInt(j.B1, 0);
            this.f2940e = typedArrayObtainStyledAttributes.getInt(j.C1, 0);
            this.f2941f = typedArrayObtainStyledAttributes.getBoolean(j.f33380z1, true);
            this.f2942g = typedArrayObtainStyledAttributes.getBoolean(j.f33370x1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            s0 s0VarU = s0.u(f.this.f2931c, attributeSet, j.D1);
            this.f2944i = s0VarU.n(j.G1, 0);
            this.f2945j = (s0VarU.k(j.J1, this.f2938c) & (-65536)) | (s0VarU.k(j.K1, this.f2939d) & 65535);
            this.f2946k = s0VarU.p(j.L1);
            this.f2947l = s0VarU.p(j.M1);
            this.f2948m = s0VarU.n(j.E1, 0);
            this.f2949n = c(s0VarU.o(j.N1));
            this.f2950o = s0VarU.k(j.U1, 4096);
            this.f2951p = c(s0VarU.o(j.O1));
            this.f2952q = s0VarU.k(j.Y1, 4096);
            int i11 = j.P1;
            if (s0VarU.s(i11)) {
                this.f2953r = s0VarU.a(i11, false) ? 1 : 0;
            } else {
                this.f2953r = this.f2940e;
            }
            this.f2954s = s0VarU.a(j.H1, false);
            this.f2955t = s0VarU.a(j.I1, this.f2941f);
            this.f2956u = s0VarU.a(j.F1, this.f2942g);
            this.f2957v = s0VarU.k(j.Z1, -1);
            this.f2961z = s0VarU.o(j.Q1);
            this.f2958w = s0VarU.n(j.R1, 0);
            this.f2959x = s0VarU.o(j.T1);
            String strO = s0VarU.o(j.S1);
            this.f2960y = strO;
            boolean z11 = strO != null;
            if (z11 && this.f2958w == 0 && this.f2959x == null) {
                this.A = (androidx.core.view.b) e(strO, f.f2928f, f.this.f2930b);
            } else {
                if (z11) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = s0VarU.p(j.V1);
            this.C = s0VarU.p(j.f33250a2);
            int i12 = j.X1;
            if (s0VarU.s(i12)) {
                this.E = b0.e(s0VarU.k(i12, -1), this.E);
            } else {
                this.E = null;
            }
            int i13 = j.W1;
            if (s0VarU.s(i13)) {
                this.D = s0VarU.c(i13);
            } else {
                this.D = null;
            }
            s0VarU.x();
            this.f2943h = false;
        }

        public void h() {
            this.f2937b = 0;
            this.f2938c = 0;
            this.f2939d = 0;
            this.f2940e = 0;
            this.f2941f = true;
            this.f2942g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f2927e = clsArr;
        f2928f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f2931c = context;
        Object[] objArr = {context};
        this.f2929a = objArr;
        this.f2930b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z11 = false;
        boolean z12 = false;
        String str = null;
        while (!z11) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z12 && name2.equals(str)) {
                        z12 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z11 = true;
                    }
                }
            } else if (!z12) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z12 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f2932d == null) {
            this.f2932d = a(this.f2931c);
        }
        return this.f2932d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i11, Menu menu) {
        if (!(menu instanceof g7.a)) {
            super.inflate(i11, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z11 = false;
        try {
            try {
                layout = this.f2931c.getResources().getLayout(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z11 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z11) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            } catch (XmlPullParserException e12) {
                throw new InflateException("Error inflating menu XML", e12);
            }
        } catch (Throwable th2) {
            if (z11) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
