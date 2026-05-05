package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o f8253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8254b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8255c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8256d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f8257e = null;

    public e(@NonNull o oVar) {
        this.f8253a = oVar;
    }

    @Override // androidx.recyclerview.widget.o
    public void a(int i11, int i12) {
        int i13;
        if (this.f8254b == 1 && i11 >= (i13 = this.f8255c)) {
            int i14 = this.f8256d;
            if (i11 <= i13 + i14) {
                this.f8256d = i14 + i12;
                this.f8255c = Math.min(i11, i13);
                return;
            }
        }
        e();
        this.f8255c = i11;
        this.f8256d = i12;
        this.f8254b = 1;
    }

    @Override // androidx.recyclerview.widget.o
    public void b(int i11, int i12) {
        int i13;
        if (this.f8254b == 2 && (i13 = this.f8255c) >= i11 && i13 <= i11 + i12) {
            this.f8256d += i12;
            this.f8255c = i11;
        } else {
            e();
            this.f8255c = i11;
            this.f8256d = i12;
            this.f8254b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.o
    public void c(int i11, int i12, Object obj) {
        int i13;
        if (this.f8254b == 3) {
            int i14 = this.f8255c;
            int i15 = this.f8256d;
            if (i11 <= i14 + i15 && (i13 = i11 + i12) >= i14 && this.f8257e == obj) {
                this.f8255c = Math.min(i11, i14);
                this.f8256d = Math.max(i15 + i14, i13) - this.f8255c;
                return;
            }
        }
        e();
        this.f8255c = i11;
        this.f8256d = i12;
        this.f8257e = obj;
        this.f8254b = 3;
    }

    @Override // androidx.recyclerview.widget.o
    public void d(int i11, int i12) {
        e();
        this.f8253a.d(i11, i12);
    }

    public void e() {
        int i11 = this.f8254b;
        if (i11 == 0) {
            return;
        }
        if (i11 == 1) {
            this.f8253a.a(this.f8255c, this.f8256d);
        } else if (i11 == 2) {
            this.f8253a.b(this.f8255c, this.f8256d);
        } else if (i11 == 3) {
            this.f8253a.c(this.f8255c, this.f8256d, this.f8257e);
        }
        this.f8257e = null;
        this.f8254b = 0;
    }
}
