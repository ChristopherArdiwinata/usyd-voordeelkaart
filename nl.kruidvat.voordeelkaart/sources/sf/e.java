package sf;

import com.adyen.threeds2.R;
import f70.e1;
import f70.k0;
import f70.k2;
import kotlin.Metadata;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: DispatcherProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0011¨\u0006\u0014"}, d2 = {"Lsf/e;", "", "<init>", "()V", "Lkotlin/Function0;", "Lf70/k2;", "b", "Lz30/a;", "mainFactory", "Lf70/k0;", "c", "defaultFactory", "d", "ioFactory", "()Lf70/k2;", "Main", "a", "()Lf70/k0;", "Default", "IO", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f69090a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static z30.a<? extends k2> mainFactory = c.f69096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static z30.a<? extends k0> defaultFactory = a.f69094b;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static z30.a<? extends k0> ioFactory = b.f69095b;

    /* JADX INFO: compiled from: DispatcherProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/k0;", "a", "()Lf70/k0;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.a<k0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f69094b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k0 invoke() {
            return e1.a();
        }
    }

    /* JADX INFO: compiled from: DispatcherProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/k0;", "a", "()Lf70/k0;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.a<k0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f69095b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k0 invoke() {
            return e1.b();
        }
    }

    /* JADX INFO: compiled from: DispatcherProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/k2;", "a", "()Lf70/k2;"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.a<k2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f69096b = new c();

        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k2 invoke() {
            return e1.c();
        }
    }

    private e() {
    }

    public final k0 a() {
        return defaultFactory.invoke();
    }

    public final k0 b() {
        return ioFactory.invoke();
    }

    public final k2 c() {
        return mainFactory.invoke();
    }
}
