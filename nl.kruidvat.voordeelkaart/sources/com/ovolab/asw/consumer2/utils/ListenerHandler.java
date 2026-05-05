package com.ovolab.asw.consumer2.utils;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: ListenerHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "T", "", "<init>", "()V", "listener", "Ll30/j0;", "registerListener", "(Ljava/lang/Object;)V", "unRegisterListener", "Lkotlin/Function1;", "operation", "notify", "(Lz30/l;)V", "Ljava/util/concurrent/CopyOnWriteArrayList;", "list", "Ljava/util/concurrent/CopyOnWriteArrayList;", "", "getSize", "()I", "size", "Companion", "utils_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class ListenerHandler<T> {
    public static final String TAG = "ListenerHandler";
    private final CopyOnWriteArrayList<T> list = new CopyOnWriteArrayList<>();

    public final int getSize() {
        return this.list.size();
    }

    public final void notify(l<? super T, j0> operation) {
        s.i(operation, "operation");
        Iterator<T> it = this.list.iterator();
        s.h(it, "iterator(...)");
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
    }

    public final void registerListener(T listener) {
        this.list.add(listener);
    }

    public final void unRegisterListener(T listener) {
        this.list.remove(listener);
    }
}
