package com.bumptech.glide;

import com.bumptech.glide.l;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private co.c<? super TranscodeType> f14040a = co.a.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    final co.c<? super TranscodeType> b() {
        return this.f14040a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return fo.l.e(this.f14040a, ((l) obj).f14040a);
        }
        return false;
    }

    public int hashCode() {
        co.c<? super TranscodeType> cVar = this.f14040a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
