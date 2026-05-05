package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.page.Component;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.PageController;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: ComponentsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0017\u0010\u0012J$\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lna0/j;", "", "<init>", "()V", "", "components", "delimiters", "", "pageSize", "", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "b", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "componentsList", "c", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "componentId", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageId", "Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "g", "pageCode", "f", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fieldsRequested", "h", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "j", "()Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "componentController", "Lcom/ovolab/asw/consumer2/network/network/controller/PageController;", "k", "()Lcom/ovolab/asw/consumer2/network/network/controller/PageController;", "pageController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: compiled from: ComponentsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ComponentsRepository", f = "ComponentsRepository.kt", l = {41}, m = "fetchComponent", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f51889b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51891d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51889b = obj;
            this.f51891d |= Integer.MIN_VALUE;
            return j.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: ComponentsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ComponentsRepository", f = "ComponentsRepository.kt", l = {33}, m = "fetchComponents", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f51893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51894c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51896e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51894c = obj;
            this.f51896e |= Integer.MIN_VALUE;
            return j.this.c(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: ComponentsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ComponentsRepository", f = "ComponentsRepository.kt", l = {R.styleable.AppCompatTheme_colorControlActivated}, m = "fetchPagesByCode", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f51898b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51900d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51898b = obj;
            this.f51900d |= Integer.MIN_VALUE;
            return j.this.f(null, this);
        }
    }

    /* JADX INFO: compiled from: ComponentsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ComponentsRepository", f = "ComponentsRepository.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "fetchPagesById", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f51902b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f51904d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51902b = obj;
            this.f51904d |= Integer.MIN_VALUE;
            return j.this.g(null, this);
        }
    }

    /* JADX INFO: compiled from: ComponentsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.ComponentsRepository", f = "ComponentsRepository.kt", l = {R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "fetchPagesByPageLabelOrId", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51907c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51909e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51907c = obj;
            this.f51909e |= Integer.MIN_VALUE;
            return j.this.h(null, null, this);
        }
    }

    public static /* synthetic */ Object d(j jVar, String str, String str2, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            str2 = ",";
        }
        if ((i12 & 4) != 0) {
            i11 = 10;
        }
        return jVar.b(str, str2, i11, continuation);
    }

    public static /* synthetic */ Object e(j jVar, List list, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 10;
        }
        return jVar.c(list, i11, continuation);
    }

    public static /* synthetic */ Object i(j jVar, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return jVar.h(str, fieldsRequested, continuation);
    }

    private final ComponentController j() {
        return KVApp.INSTANCE.getApis().getComponentController();
    }

    private final PageController k() {
        return KVApp.INSTANCE.getApis().getPageController();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r11, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.page.Component> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof na0.j.a
            if (r0 == 0) goto L14
            r0 = r12
            na0.j$a r0 = (na0.j.a) r0
            int r1 = r0.f51891d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51891d = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            na0.j$a r0 = new na0.j$a
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r7.f51889b
            java.lang.Object r0 = q30.b.f()
            int r1 = r7.f51891d
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r11 = r7.f51888a
            java.lang.String r11 = (java.lang.String) r11
            l30.v.b(r12)
            goto L56
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            l30.v.b(r12)
            com.ovolab.asw.consumer2.network.network.controller.ComponentController r1 = r10.j()
            com.ovolab.asw.consumer2.network.services.FieldsRequested r6 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r11)
            r7.f51888a = r12
            r7.f51891d = r2
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 14
            r9 = 0
            r2 = r11
            java.lang.Object r12 = com.ovolab.asw.consumer2.network.network.controller.ComponentController.getComponent$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L56
            return r0
        L56:
            r11 = r12
            com.ovolab.asw.consumer2.network.network.ResponseApi r11 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r11
            boolean r11 = r11.isSuccessful()
            r0 = 0
            if (r11 == 0) goto L61
            goto L62
        L61:
            r12 = r0
        L62:
            com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
            if (r12 == 0) goto L6d
            java.lang.Object r11 = r12.getBody()
            com.ovolab.asw.consumer2.network.model.page.Component r11 = (com.ovolab.asw.consumer2.network.model.page.Component) r11
            return r11
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.j.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object b(String str, String str2, int i11, Continuation<? super List<? extends Component>> continuation) {
        List<String> listP0;
        return (str == null || (listP0 = x60.r.P0(str, new String[]{str2}, false, 0, 6, null)) == null) ? kotlin.collections.u.n() : c(listP0, i11, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.util.List<java.lang.String> r17, int r18, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ovolab.asw.consumer2.network.model.page.Component>> r19) {
        /*
            r16 = this;
            r0 = r19
            boolean r1 = r0 instanceof na0.j.b
            if (r1 == 0) goto L18
            r1 = r0
            na0.j$b r1 = (na0.j.b) r1
            int r2 = r1.f51896e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f51896e = r2
            r2 = r16
        L16:
            r13 = r1
            goto L20
        L18:
            na0.j$b r1 = new na0.j$b
            r2 = r16
            r1.<init>(r0)
            goto L16
        L20:
            java.lang.Object r0 = r13.f51894c
            java.lang.Object r1 = q30.b.f()
            int r3 = r13.f51896e
            r4 = 1
            if (r3 == 0) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r1 = r13.f51892a
            java.util.List r1 = (java.util.List) r1
            l30.v.b(r0)
            goto L68
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            l30.v.b(r0)
            com.ovolab.asw.consumer2.network.network.controller.ComponentController r3 = r2.j()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.b.d(r18)
            com.ovolab.asw.consumer2.network.services.FieldsRequested r12 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.l.a(r17)
            r13.f51892a = r0
            r0 = r18
            r13.f51893b = r0
            r13.f51896e = r4
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = 238(0xee, float:3.34E-43)
            r15 = 0
            r4 = r17
            java.lang.Object r0 = com.ovolab.asw.consumer2.network.network.controller.ComponentController.getComponents$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r0 != r1) goto L68
            return r1
        L68:
            r1 = r0
            com.ovolab.asw.consumer2.network.network.ResponseApi r1 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r1
            boolean r1 = r1.isSuccessful()
            r3 = 0
            if (r1 == 0) goto L73
            goto L74
        L73:
            r0 = r3
        L74:
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.getBody()
            r3 = r0
            com.ovolab.asw.consumer2.network.model.page.ComponentList r3 = (com.ovolab.asw.consumer2.network.model.page.ComponentList) r3
        L7f:
            if (r3 == 0) goto L89
            java.util.List r0 = r3.getComponent()
            if (r0 != 0) goto L88
            goto L89
        L88:
            return r0
        L89:
            java.util.List r0 = kotlin.collections.u.n()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.j.c(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r10, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.page.PageAdapted> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof na0.j.c
            if (r0 == 0) goto L14
            r0 = r11
            na0.j$c r0 = (na0.j.c) r0
            int r1 = r0.f51900d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51900d = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            na0.j$c r0 = new na0.j$c
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f51898b
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f51900d
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r10 = r6.f51897a
            java.lang.String r10 = (java.lang.String) r10
            l30.v.b(r11)
            goto L54
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            l30.v.b(r11)
            com.ovolab.asw.consumer2.network.network.controller.PageController r1 = r9.k()
            com.ovolab.asw.consumer2.network.services.FieldsRequested r5 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.l.a(r10)
            r6.f51897a = r11
            r6.f51900d = r2
            r3 = 0
            r4 = 0
            r7 = 6
            r8 = 0
            r2 = r10
            java.lang.Object r11 = com.ovolab.asw.consumer2.network.network.controller.PageController.getPage$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r11 != r0) goto L54
            return r0
        L54:
            r10 = r11
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            boolean r10 = r10.isSuccessful()
            r0 = 0
            if (r10 == 0) goto L5f
            goto L60
        L5f:
            r11 = r0
        L60:
            com.ovolab.asw.consumer2.network.network.ResponseApi r11 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r11
            if (r11 == 0) goto L6b
            java.lang.Object r10 = r11.getBody()
            com.ovolab.asw.consumer2.network.model.page.PageAdapted r10 = (com.ovolab.asw.consumer2.network.model.page.PageAdapted) r10
            return r10
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.j.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r6, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.page.PageAdapted> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof na0.j.d
            if (r0 == 0) goto L13
            r0 = r7
            na0.j$d r0 = (na0.j.d) r0
            int r1 = r0.f51904d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51904d = r1
            goto L18
        L13:
            na0.j$d r0 = new na0.j$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51902b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f51904d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.f51901a
            java.lang.String r6 = (java.lang.String) r6
            l30.v.b(r7)
            goto L4d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            l30.v.b(r7)
            com.ovolab.asw.consumer2.network.network.controller.PageController r7 = r5.k()
            com.ovolab.asw.consumer2.network.services.FieldsRequested r2 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f51901a = r4
            r0.f51904d = r3
            java.lang.Object r7 = r7.getPage(r6, r2, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            r6 = r7
            com.ovolab.asw.consumer2.network.network.ResponseApi r6 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r6
            boolean r6 = r6.isSuccessful()
            r0 = 0
            if (r6 == 0) goto L58
            goto L59
        L58:
            r7 = r0
        L59:
            com.ovolab.asw.consumer2.network.network.ResponseApi r7 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r7
            if (r7 == 0) goto L64
            java.lang.Object r6 = r7.getBody()
            com.ovolab.asw.consumer2.network.model.page.PageAdapted r6 = (com.ovolab.asw.consumer2.network.model.page.PageAdapted) r6
            return r6
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.j.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r10, com.ovolab.asw.consumer2.network.services.FieldsRequested r11, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.page.PageAdapted> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof na0.j.e
            if (r0 == 0) goto L14
            r0 = r12
            na0.j$e r0 = (na0.j.e) r0
            int r1 = r0.f51909e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51909e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            na0.j$e r0 = new na0.j$e
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f51907c
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f51909e
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r10 = r6.f51906b
            com.ovolab.asw.consumer2.network.services.FieldsRequested r10 = (com.ovolab.asw.consumer2.network.services.FieldsRequested) r10
            java.lang.Object r10 = r6.f51905a
            java.lang.String r10 = (java.lang.String) r10
            l30.v.b(r12)
            goto L5d
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            l30.v.b(r12)
            com.ovolab.asw.consumer2.network.network.controller.PageController r1 = r9.k()
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r10)
            r6.f51905a = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r11)
            r6.f51906b = r12
            r6.f51909e = r2
            r2 = 0
            r4 = 0
            r7 = 5
            r8 = 0
            r3 = r10
            r5 = r11
            java.lang.Object r12 = com.ovolab.asw.consumer2.network.network.controller.PageController.getPage$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r12 != r0) goto L5d
            return r0
        L5d:
            r10 = r12
            com.ovolab.asw.consumer2.network.network.ResponseApi r10 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r10
            boolean r10 = r10.isSuccessful()
            r11 = 0
            if (r10 == 0) goto L68
            goto L69
        L68:
            r12 = r11
        L69:
            com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
            if (r12 == 0) goto L74
            java.lang.Object r10 = r12.getBody()
            com.ovolab.asw.consumer2.network.model.page.PageAdapted r10 = (com.ovolab.asw.consumer2.network.model.page.PageAdapted) r10
            return r10
        L74:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.j.h(java.lang.String, com.ovolab.asw.consumer2.network.services.FieldsRequested, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
