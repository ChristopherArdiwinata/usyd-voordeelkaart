package w9;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import u9.t;

/* JADX INFO: compiled from: FlowBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "Lu9/t;", "db", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lfa/b;", "block", "Li70/g;", "a", "(Lu9/t;Z[Ljava/lang/String;Lz30/l;)Li70/g;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<R> implements i70.g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f83492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f83493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f83494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l f83495d;

        /* JADX INFO: renamed from: w9.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        public static final class C1240a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f83496a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t f83497b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f83498c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.l f83499d;

            /* JADX INFO: renamed from: w9.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", l = {224, 223}, m = "emit")
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1241a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f83500a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f83501b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f83502c;

                public C1241a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f83500a = obj;
                    this.f83501b |= Integer.MIN_VALUE;
                    return C1240a.this.emit(null, this);
                }
            }

            public C1240a(i70.h hVar, t tVar, boolean z11, z30.l lVar) {
                this.f83496a = hVar;
                this.f83497b = tVar;
                this.f83498c = z11;
                this.f83499d = lVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof w9.j.a.C1240a.C1241a
                    if (r0 == 0) goto L13
                    r0 = r9
                    w9.j$a$a$a r0 = (w9.j.a.C1240a.C1241a) r0
                    int r1 = r0.f83501b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f83501b = r1
                    goto L18
                L13:
                    w9.j$a$a$a r0 = new w9.j$a$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f83500a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f83501b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    l30.v.b(r9)
                    goto L63
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.f83502c
                    i70.h r8 = (i70.h) r8
                    l30.v.b(r9)
                    goto L57
                L3c:
                    l30.v.b(r9)
                    i70.h r9 = r7.f83496a
                    java.util.Set r8 = (java.util.Set) r8
                    u9.t r8 = r7.f83497b
                    boolean r2 = r7.f83498c
                    z30.l r5 = r7.f83499d
                    r0.f83502c = r9
                    r0.f83501b = r4
                    java.lang.Object r8 = aa.a.d(r8, r4, r2, r5, r0)
                    if (r8 != r1) goto L54
                    goto L62
                L54:
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L57:
                    r2 = 0
                    r0.f83502c = r2
                    r0.f83501b = r3
                    java.lang.Object r8 = r8.emit(r9, r0)
                    if (r8 != r1) goto L63
                L62:
                    return r1
                L63:
                    l30.j0 r8 = l30.j0.f45804a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: w9.j.a.C1240a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(i70.g gVar, t tVar, boolean z11, z30.l lVar) {
            this.f83492a = gVar;
            this.f83493b = tVar;
            this.f83494c = z11;
            this.f83495d = lVar;
        }

        @Override // i70.g
        public Object collect(i70.h hVar, Continuation continuation) {
            Object objCollect = this.f83492a.collect(new C1240a(hVar, this.f83493b, this.f83494c, this.f83495d), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    public static final <R> i70.g<R> a(t db2, boolean z11, String[] tableNames, z30.l<? super fa.b, ? extends R> block) {
        s.i(db2, "db");
        s.i(tableNames, "tableNames");
        s.i(block, "block");
        return new a(i70.i.n(db2.u().j((String[]) Arrays.copyOf(tableNames, tableNames.length), true)), db2, z11, block);
    }
}
