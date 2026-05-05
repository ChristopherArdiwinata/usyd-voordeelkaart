package com.google.protobuf;

import java.util.List;

/* JADX INFO: compiled from: LazyStringList.java */
/* JADX INFO: loaded from: classes4.dex */
public interface j0 extends List {
    Object getRaw(int i11);

    List<?> getUnderlyingElements();

    j0 getUnmodifiableView();

    void z(i iVar);
}
