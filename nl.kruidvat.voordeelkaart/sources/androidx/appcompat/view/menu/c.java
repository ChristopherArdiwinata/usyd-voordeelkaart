package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: ListMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f3044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f3045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f3046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f3047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f3048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f3049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j.a f3050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f3051i;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3052a = -1;

        public a() {
            a();
        }

        void a() {
            g gVarV = c.this.f3045c.v();
            if (gVarV != null) {
                ArrayList<g> arrayListZ = c.this.f3045c.z();
                int size = arrayListZ.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (arrayListZ.get(i11) == gVarV) {
                        this.f3052a = i11;
                        return;
                    }
                }
            }
            this.f3052a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i11) {
            ArrayList<g> arrayListZ = c.this.f3045c.z();
            int i12 = i11 + c.this.f3047e;
            int i13 = this.f3052a;
            if (i13 >= 0 && i12 >= i13) {
                i12++;
            }
            return arrayListZ.get(i12);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f3045c.z().size() - c.this.f3047e;
            return this.f3052a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f3044b.inflate(cVar.f3049g, viewGroup, false);
            }
            ((k.a) view).c(getItem(i11), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i11) {
        this(i11, 0);
        this.f3043a = context;
        this.f3044b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f3051i == null) {
            this.f3051i = new a();
        }
        return this.f3051i;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z11) {
        j.a aVar = this.f3050h;
        if (aVar != null) {
            aVar.b(eVar, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(j.a aVar) {
        this.f3050h = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f3050h;
        if (aVar == null) {
            return true;
        }
        aVar.c(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(boolean z11) {
        a aVar = this.f3051i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        if (this.f3048f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f3048f);
            this.f3043a = contextThemeWrapper;
            this.f3044b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f3043a != null) {
            this.f3043a = context;
            if (this.f3044b == null) {
                this.f3044b = LayoutInflater.from(context);
            }
        }
        this.f3045c = eVar;
        a aVar = this.f3051i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public k j(ViewGroup viewGroup) {
        if (this.f3046d == null) {
            this.f3046d = (ExpandedMenuView) this.f3044b.inflate(h0.g.f33212g, viewGroup, false);
            if (this.f3051i == null) {
                this.f3051i = new a();
            }
            this.f3046d.setAdapter((ListAdapter) this.f3051i);
            this.f3046d.setOnItemClickListener(this);
        }
        return this.f3046d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        this.f3045c.N(this.f3051i.getItem(i11), this, 0);
    }

    public c(int i11, int i12) {
        this.f3049g = i11;
        this.f3048f = i12;
    }
}
