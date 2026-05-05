package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f3054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3055b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f3058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3059f;

    public d(e eVar, LayoutInflater layoutInflater, boolean z11, int i11) {
        this.f3057d = z11;
        this.f3058e = layoutInflater;
        this.f3054a = eVar;
        this.f3059f = i11;
        a();
    }

    void a() {
        g gVarV = this.f3054a.v();
        if (gVarV != null) {
            ArrayList<g> arrayListZ = this.f3054a.z();
            int size = arrayListZ.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (arrayListZ.get(i11) == gVarV) {
                    this.f3055b = i11;
                    return;
                }
            }
        }
        this.f3055b = -1;
    }

    public e b() {
        return this.f3054a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i11) {
        ArrayList<g> arrayListZ = this.f3057d ? this.f3054a.z() : this.f3054a.E();
        int i12 = this.f3055b;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return arrayListZ.get(i11);
    }

    public void d(boolean z11) {
        this.f3056c = z11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f3055b < 0 ? (this.f3057d ? this.f3054a.z() : this.f3054a.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f3058e.inflate(this.f3059f, viewGroup, false);
        }
        int groupId = getItem(i11).getGroupId();
        int i12 = i11 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f3054a.G() && groupId != (i12 >= 0 ? getItem(i12).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f3056c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i11), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
