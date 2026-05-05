package androidx.glance.appwidget.protobuf;

import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes3.dex */
interface d0 {
    void makeImmutableListAt(Object obj, long j11);

    <L> void mergeListsAt(Object obj, Object obj2, long j11);

    <L> List<L> mutableListAt(Object obj, long j11);
}
