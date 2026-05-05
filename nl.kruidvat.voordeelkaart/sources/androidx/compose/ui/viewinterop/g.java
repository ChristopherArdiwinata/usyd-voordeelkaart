package androidx.compose.ui.viewinterop;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import o4.m;
import z30.p;

/* JADX INFO: compiled from: AndroidViewHolder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B5\u0012,\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ;\u0010\r\u001a\u00020\u00042,\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0006¢\u0006\u0004\b\r\u0010\tRH\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\tR)\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/viewinterop/g;", "Lo4/m$c;", "Lkotlin/Function1;", "Lu4/g;", "Ll30/j0;", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "Landroidx/compose/ui/viewinterop/OnRequesterReady;", "onRequesterReady", "<init>", "(Lz30/l;)V", "I2", "()V", "J2", "Z2", "p", "Lz30/l;", "getOnRequesterReady", "()Lz30/l;", "setOnRequesterReady", "q", "getRequester", "requester", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g extends m.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super z30.l<? super u4.g, j0>, j0> onRequesterReady;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final z30.l<u4.g, j0> requester = new a();

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu4/g;", "rect", "Ll30/j0;", "a", "(Lu4/g;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.l<u4.g, j0> {

        /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", f = "AndroidViewHolder.android.kt", l = {763}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0054a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f5107a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f5108b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u4.g f5109c;

            /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.g$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu4/g;", "a", "()Lu4/g;"}, k = 3, mv = {2, 0, 0})
            static final class C0055a extends u implements z30.a<u4.g> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u4.g f5110b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0055a(u4.g gVar) {
                    super(0);
                    this.f5110b = gVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final u4.g invoke() {
                    return this.f5110b;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0054a(g gVar, u4.g gVar2, Continuation<? super C0054a> continuation) {
                super(2, continuation);
                this.f5108b = gVar;
                this.f5109c = gVar2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0054a(this.f5108b, this.f5109c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0054a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f5107a;
                if (i11 == 0) {
                    v.b(obj);
                    g gVar = this.f5108b;
                    C0055a c0055a = new C0055a(this.f5109c);
                    this.f5107a = 1;
                    if (r5.b.a(gVar, c0055a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        a() {
            super(1);
        }

        public final void a(u4.g gVar) {
            if (g.this.getIsAttached()) {
                f70.k.d(g.this.y2(), null, null, new C0054a(g.this, gVar, null), 3, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(u4.g gVar) {
            a(gVar);
            return j0.f45804a;
        }
    }

    public g(z30.l<? super z30.l<? super u4.g, j0>, j0> lVar) {
        this.onRequesterReady = lVar;
    }

    @Override // o4.m.c
    public void I2() {
        this.onRequesterReady.invoke(this.requester);
    }

    @Override // o4.m.c
    public void J2() {
        this.onRequesterReady.invoke(null);
    }

    public final void Z2(z30.l<? super z30.l<? super u4.g, j0>, j0> onRequesterReady) {
        this.onRequesterReady = onRequesterReady;
        if (getIsAttached()) {
            onRequesterReady.invoke(this.requester);
        }
    }
}
