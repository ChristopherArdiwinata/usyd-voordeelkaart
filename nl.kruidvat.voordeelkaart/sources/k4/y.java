package k4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Saver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a[\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00032\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\b\"\u0004\b\u0000\u0010\u000b¢\u0006\u0004\b\f\u0010\r\"\"\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Original", "", "Saveable", "Lkotlin/Function2;", "Lk4/z;", "save", "Lkotlin/Function1;", "restore", "Lk4/v;", "e", "(Lz30/p;Lz30/l;)Lk4/v;", "T", "f", "()Lk4/v;", "a", "Lk4/v;", "AutoSaver", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v<Object, Object> f43094a = e(new z30.p() { // from class: k4.w
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return y.c((z) obj, obj2);
        }
    }, new z30.l() { // from class: k4.x
        @Override // z30.l
        public final Object invoke(Object obj) {
            return y.d(obj);
        }
    });

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    /* JADX INFO: compiled from: Saver.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"k4/y$a", "Lk4/v;", "Lk4/z;", "value", "b", "(Lk4/z;Ljava/lang/Object;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<Original, Saveable> implements v<Original, Saveable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<z, Original, Saveable> f43095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Saveable, Original> f43096b;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super z, ? super Original, ? extends Saveable> pVar, z30.l<? super Saveable, ? extends Original> lVar) {
            this.f43095a = pVar;
            this.f43096b = lVar;
        }

        @Override // k4.v
        public Original a(Saveable value) {
            return this.f43096b.invoke(value);
        }

        @Override // k4.v
        public Saveable b(z zVar, Original original) {
            return this.f43095a.invoke(zVar, original);
        }
    }

    public static final <Original, Saveable> v<Original, Saveable> e(z30.p<? super z, ? super Original, ? extends Saveable> pVar, z30.l<? super Saveable, ? extends Original> lVar) {
        return new a(pVar, lVar);
    }

    public static final <T> v<T, Object> f() {
        v<T, Object> vVar = (v<T, Object>) f43094a;
        kotlin.jvm.internal.s.g(vVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(z zVar, Object obj) {
        return obj;
    }
}
