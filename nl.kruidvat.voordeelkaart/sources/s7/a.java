package s7;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import s7.b;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f67337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f67338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f67339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f67340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f67341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C1042a f67342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f67343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected s7.b f67344h;

    /* JADX INFO: renamed from: s7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C1042a extends ContentObserver {
        C1042a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f67337a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f67337a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z11) {
        e(context, cursor, z11 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorI = i(cursor);
        if (cursorI != null) {
            cursorI.close();
        }
    }

    @Override // s7.b.a
    public Cursor c() {
        return this.f67339c;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i11) {
        if ((i11 & 1) == 1) {
            i11 |= 2;
            this.f67338b = true;
        } else {
            this.f67338b = false;
        }
        boolean z11 = cursor != null;
        this.f67339c = cursor;
        this.f67337a = z11;
        this.f67340d = context;
        this.f67341e = z11 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i11 & 2) == 2) {
            this.f67342f = new C1042a();
            this.f67343g = new b();
        } else {
            this.f67342f = null;
            this.f67343g = null;
        }
        if (z11) {
            C1042a c1042a = this.f67342f;
            if (c1042a != null) {
                cursor.registerContentObserver(c1042a);
            }
            DataSetObserver dataSetObserver = this.f67343g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f67337a || (cursor = this.f67339c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
        if (!this.f67337a) {
            return null;
        }
        this.f67339c.moveToPosition(i11);
        if (view == null) {
            view = f(this.f67340d, this.f67339c, viewGroup);
        }
        d(view, this.f67340d, this.f67339c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f67344h == null) {
            this.f67344h = new s7.b(this);
        }
        return this.f67344h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        Cursor cursor;
        if (!this.f67337a || (cursor = this.f67339c) == null) {
            return null;
        }
        cursor.moveToPosition(i11);
        return this.f67339c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        Cursor cursor;
        if (this.f67337a && (cursor = this.f67339c) != null && cursor.moveToPosition(i11)) {
            return this.f67339c.getLong(this.f67341e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (!this.f67337a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f67339c.moveToPosition(i11)) {
            if (view == null) {
                view = g(this.f67340d, this.f67339c, viewGroup);
            }
            d(view, this.f67340d, this.f67339c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i11);
    }

    protected void h() {
        Cursor cursor;
        if (!this.f67338b || (cursor = this.f67339c) == null || cursor.isClosed()) {
            return;
        }
        this.f67337a = this.f67339c.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f67339c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C1042a c1042a = this.f67342f;
            if (c1042a != null) {
                cursor2.unregisterContentObserver(c1042a);
            }
            DataSetObserver dataSetObserver = this.f67343g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f67339c = cursor;
        if (cursor == null) {
            this.f67341e = -1;
            this.f67337a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C1042a c1042a2 = this.f67342f;
        if (c1042a2 != null) {
            cursor.registerContentObserver(c1042a2);
        }
        DataSetObserver dataSetObserver2 = this.f67343g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f67341e = cursor.getColumnIndexOrThrow("_id");
        this.f67337a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
