package s7;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f67348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f67349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f67350k;

    @Deprecated
    public c(Context context, int i11, Cursor cursor, boolean z11) {
        super(context, cursor, z11);
        this.f67349j = i11;
        this.f67348i = i11;
        this.f67350k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // s7.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f67350k.inflate(this.f67349j, viewGroup, false);
    }

    @Override // s7.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f67350k.inflate(this.f67348i, viewGroup, false);
    }
}
