package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MutexUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aJ\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H\u0081\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"R", "Lo70/a;", "", "owner", "Lkotlin/Function1;", "", "block", "withTryLock", "(Lo70/a;Ljava/lang/Object;Lz30/l;)Ljava/lang/Object;", "datastore-core"}, k = 2, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class MutexUtilsKt {
    public static final <R> R withTryLock(o70.a aVar, Object obj, z30.l<? super Boolean, ? extends R> block) {
        s.i(aVar, "<this>");
        s.i(block, "block");
        boolean zE = aVar.e(obj);
        try {
            return block.invoke(Boolean.valueOf(zE));
        } finally {
            q.b(1);
            if (zE) {
                aVar.k(obj);
            }
            q.a(1);
        }
    }

    public static /* synthetic */ Object withTryLock$default(o70.a aVar, Object obj, z30.l block, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        s.i(aVar, "<this>");
        s.i(block, "block");
        boolean zE = aVar.e(obj);
        try {
            return block.invoke(Boolean.valueOf(zE));
        } finally {
            q.b(1);
            if (zE) {
                aVar.k(obj);
            }
            q.a(1);
        }
    }
}
