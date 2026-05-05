package o8;

import android.content.Context;
import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;

/* JADX INFO: compiled from: IdleEventBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aZ\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0080@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onIdle", "block", "a", "(Landroid/content/Context;Lz30/l;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: IdleEventBroadcastReceiver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2", f = "IdleEventBroadcastReceiver.kt", l = {R.styleable.AppCompatTheme_panelMenuListWidth}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f56853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f56854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super T>, Object> f56855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super j0>, Object> f56856e;

        /* JADX INFO: renamed from: o8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IdleEventBroadcastReceiver.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0882a extends u implements z30.a<j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f56857b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.l<Continuation<? super j0>, Object> f56858c;

            /* JADX INFO: renamed from: o8.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: IdleEventBroadcastReceiver.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$1", f = "IdleEventBroadcastReceiver.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
            static final class C0883a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f56859a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z30.l<Continuation<? super j0>, Object> f56860b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0883a(z30.l<? super Continuation<? super j0>, ? extends Object> lVar, Continuation<? super C0883a> continuation) {
                    super(2, continuation);
                    this.f56860b = lVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0883a(this.f56860b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0883a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f56859a;
                    if (i11 == 0) {
                        v.b(obj);
                        z30.l<Continuation<? super j0>, Object> lVar = this.f56860b;
                        this.f56859a = 1;
                        if (lVar.invoke(this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0882a(o0 o0Var, z30.l<? super Continuation<? super j0>, ? extends Object> lVar) {
                super(0);
                this.f56857b = o0Var;
                this.f56858c = lVar;
            }

            public final void a() {
                f70.k.d(this.f56857b, null, null, new C0883a(this.f56858c, null), 3, null);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ j0 invoke() {
                a();
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Context context, z30.l<? super Continuation<? super T>, ? extends Object> lVar, z30.l<? super Continuation<? super j0>, ? extends Object> lVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f56854c = context;
            this.f56855d = lVar;
            this.f56856e = lVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f56854c, this.f56855d, this.f56856e, continuation);
            aVar.f56853b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Object objF = q30.b.f();
            int i11 = this.f56852a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) this.f56853b;
                try {
                    v.b(obj);
                    this.f56854c.unregisterReceiver(dVar);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    this.f56854c.unregisterReceiver(dVar);
                    throw th;
                }
            }
            v.b(obj);
            d dVar2 = new d(new C0882a((o0) this.f56853b, this.f56856e));
            this.f56854c.registerReceiver(dVar2, d.INSTANCE.a());
            try {
                dVar2.b(this.f56854c);
                z30.l<Continuation<? super T>, Object> lVar = this.f56855d;
                this.f56853b = dVar2;
                this.f56852a = 1;
                obj = lVar.invoke(this);
                if (obj == objF) {
                    return objF;
                }
                dVar = dVar2;
                this.f56854c.unregisterReceiver(dVar);
                return obj;
            } catch (Throwable th3) {
                th = th3;
                dVar = dVar2;
                this.f56854c.unregisterReceiver(dVar);
                throw th;
            }
        }
    }

    public static final <T> Object a(Context context, z30.l<? super Continuation<? super j0>, ? extends Object> lVar, z30.l<? super Continuation<? super T>, ? extends Object> lVar2, Continuation<? super T> continuation) {
        return p0.f(new a(context, lVar2, lVar, null), continuation);
    }
}
