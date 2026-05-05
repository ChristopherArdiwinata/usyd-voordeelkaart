package com.ovolab.asw.consumer2.network.network.controller;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.wishlist.ShareWishlist;
import com.ovolab.asw.consumer2.network.model.wishlist.ShareWishlistRequest;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistPaginatedResponse;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistResponse;
import com.ovolab.asw.consumer2.network.model.wishlist.WishlistsResponse;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.WishlistService;
import gk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: WishlistController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J@\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\u001bJ@\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000e0\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ4\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000e0\f2\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b \u0010!J*\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b#\u0010$J@\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b%\u0010\u001fJH\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b(\u0010)J:\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000e0\f2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\bH\u0086@¢\u0006\u0004\b,\u0010-JF\u00101\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010/\u001a\u00020\bH\u0086@¢\u0006\u0004\b1\u00102J2\u00105\u001a\u0014\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u000e0\f2\u0006\u0010*\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b5\u00106J2\u00107\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b7\u00106J\"\u00109\u001a\u0014\u0012\u0004\u0012\u000208\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u000e0\fH\u0086@¢\u0006\u0004\b9\u0010:J8\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b;\u0010<JL\u0010@\u001a\u0014\u0012\u0004\u0012\u00020?\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u000e0\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00062\n\b\u0002\u0010=\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010&H\u0086@¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010B¨\u0006C"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/WishlistController;", "", "Lcom/ovolab/asw/consumer2/network/services/WishlistService;", "service", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/WishlistService;)V", "", "userId", "", "createWishlist", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "Lgk0/y;", "getCurrentWishlist", "(Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sort", "storeCode", "getCurrentWishlistForStore", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/SortType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "getWishlist", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/SortType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wishlistName", "wishlistPrivacy", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "addProduct", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAllWishlistEntriesToCart", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "deleteWishlist", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProduct", "", "quantity", "editProductQuantity", "(Ljava/lang/String;Ljava/lang/String;ILcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wishlistCode", "private", "toggleWishlistPrivacy", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "token", "isReserved", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "updateProductReservationStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "email", "Lcom/ovolab/asw/consumer2/network/model/wishlist/ShareWishlist;", "shareWishlist", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSharedWishlist", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistsResponse;", "getAllWishlists", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSaveForLater", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/model/SortType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentPage", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistPaginatedResponse;", "getWishlistPaginated", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/WishlistService;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WishlistController {
    private final WishlistService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$addAllWishlistEntriesToCart$2, reason: invalid class name */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$addAllWishlistEntriesToCart$2", f = "WishlistController.kt", l = {108}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<WishlistResponse>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FieldsRequested fieldsRequested, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new AnonymousClass2(this.$code, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            String str = this.$code;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object objAddAllWishlistEntriesToCart = wishlistService.addAllWishlistEntriesToCart(str, fieldsRequested, this);
            return objAddAllWishlistEntriesToCart == objF ? objF : objAddAllWishlistEntriesToCart;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<WishlistResponse>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$addProduct$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$addProduct$2", f = "WishlistController.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle, R.styleable.AppCompatTheme_searchViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17872 extends m implements l<Continuation<? super y<WishlistResponse>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;
        final /* synthetic */ WishlistController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17872(String str, WishlistController wishlistController, String str2, FieldsRequested fieldsRequested, Continuation<? super C17872> continuation) {
            super(1, continuation);
            this.$code = str;
            this.this$0 = wishlistController;
            this.$productCode = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17872(this.$code, this.this$0, this.$productCode, this.$fields, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r6)
                goto L50
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                l30.v.b(r6)
                goto L3a
            L1e:
                l30.v.b(r6)
                java.lang.String r6 = r5.$code
                if (r6 == 0) goto L3d
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                java.lang.String r1 = r5.$code
                java.lang.String r2 = r5.$productCode
                com.ovolab.asw.consumer2.network.services.FieldsRequested r4 = r5.$fields
                r5.label = r3
                java.lang.Object r6 = r6.addProduct(r1, r2, r4, r5)
                if (r6 != r0) goto L3a
                goto L4f
            L3a:
                gk0.y r6 = (gk0.y) r6
                return r6
            L3d:
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                java.lang.String r1 = r5.$productCode
                com.ovolab.asw.consumer2.network.services.FieldsRequested r3 = r5.$fields
                r5.label = r2
                java.lang.Object r6 = r6.addProduct(r1, r3, r5)
                if (r6 != r0) goto L50
            L4f:
                return r0
            L50:
                gk0.y r6 = (gk0.y) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.WishlistController.C17872.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<WishlistResponse>> continuation) {
            return ((C17872) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$createWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$createWishlist$2", f = "WishlistController.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17882 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $wishlistName;
        final /* synthetic */ Boolean $wishlistPrivacy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17882(FieldsRequested fieldsRequested, String str, Boolean bool, Continuation<? super C17882> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
            this.$wishlistName = str;
            this.$wishlistPrivacy = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17882(this.$fields, this.$wishlistName, this.$wishlistPrivacy, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            String str = this.$wishlistName;
            Boolean bool = this.$wishlistPrivacy;
            this.label = 1;
            Object objCreateWishlist = wishlistService.createWishlist(fieldsRequested, str, bool, this);
            return objCreateWishlist == objF ? objF : objCreateWishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17882) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$deleteProduct$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$deleteProduct$2", f = "WishlistController.kt", l = {132, 138}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17892 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        int label;
        final /* synthetic */ WishlistController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17892(String str, WishlistController wishlistController, String str2, FieldsRequested fieldsRequested, Continuation<? super C17892> continuation) {
            super(1, continuation);
            this.$code = str;
            this.this$0 = wishlistController;
            this.$productCode = str2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17892(this.$code, this.this$0, this.$productCode, this.$fields, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r6)
                goto L50
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                l30.v.b(r6)
                goto L3a
            L1e:
                l30.v.b(r6)
                java.lang.String r6 = r5.$code
                if (r6 == 0) goto L3d
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                java.lang.String r1 = r5.$code
                java.lang.String r2 = r5.$productCode
                com.ovolab.asw.consumer2.network.services.FieldsRequested r4 = r5.$fields
                r5.label = r3
                java.lang.Object r6 = r6.deleteProduct(r1, r2, r4, r5)
                if (r6 != r0) goto L3a
                goto L4f
            L3a:
                gk0.y r6 = (gk0.y) r6
                return r6
            L3d:
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                java.lang.String r1 = r5.$productCode
                com.ovolab.asw.consumer2.network.services.FieldsRequested r3 = r5.$fields
                r5.label = r2
                java.lang.Object r6 = r6.deleteProduct(r1, r3, r5)
                if (r6 != r0) goto L50
            L4f:
                return r0
            L50:
                gk0.y r6 = (gk0.y) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.WishlistController.C17892.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17892) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$deleteWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$deleteWishlist$2", f = "WishlistController.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17902 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $code;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17902(String str, Continuation<? super C17902> continuation) {
            super(1, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17902(this.$code, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            String str = this.$code;
            this.label = 1;
            Object objDeleteWishlist = wishlistService.deleteWishlist(str, this);
            return objDeleteWishlist == objF ? objF : objDeleteWishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17902) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$editProductQuantity$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$editProductQuantity$2", f = "WishlistController.kt", l = {154, 161}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17912 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ String $productCode;
        final /* synthetic */ int $quantity;
        int label;
        final /* synthetic */ WishlistController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17912(String str, WishlistController wishlistController, String str2, int i11, FieldsRequested fieldsRequested, Continuation<? super C17912> continuation) {
            super(1, continuation);
            this.$code = str;
            this.this$0 = wishlistController;
            this.$productCode = str2;
            this.$quantity = i11;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17912(this.$code, this.this$0, this.$productCode, this.$quantity, this.$fields, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        
            if (r11 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        
            if (r11 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r11)
                r9 = r10
                goto L58
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                l30.v.b(r11)
                r9 = r10
                goto L3f
            L20:
                l30.v.b(r11)
                java.lang.String r11 = r10.$code
                if (r11 == 0) goto L42
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r11 = r10.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r4 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r11)
                java.lang.String r5 = r10.$code
                java.lang.String r6 = r10.$productCode
                int r7 = r10.$quantity
                com.ovolab.asw.consumer2.network.services.FieldsRequested r8 = r10.$fields
                r10.label = r3
                r9 = r10
                java.lang.Object r11 = r4.editProductQuantity(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L3f
                goto L57
            L3f:
                gk0.y r11 = (gk0.y) r11
                return r11
            L42:
                r9 = r10
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r11 = r9.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r11 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r11)
                java.lang.String r1 = r9.$productCode
                int r3 = r9.$quantity
                com.ovolab.asw.consumer2.network.services.FieldsRequested r4 = r9.$fields
                r9.label = r2
                java.lang.Object r11 = r11.editProductQuantity(r1, r3, r4, r10)
                if (r11 != r0) goto L58
            L57:
                return r0
            L58:
                gk0.y r11 = (gk0.y) r11
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.WishlistController.C17912.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17912) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getAllWishlists$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getAllWishlists$2", f = "WishlistController.kt", l = {233}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17922 extends m implements l<Continuation<? super y<WishlistsResponse>>, Object> {
        int label;

        C17922(Continuation<? super C17922> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17922(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            this.label = 1;
            Object allWishlists = wishlistService.getAllWishlists(this);
            return allWishlists == objF ? objF : allWishlists;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<WishlistsResponse>> continuation) {
            return ((C17922) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getCurrentWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getCurrentWishlist$2", f = "WishlistController.kt", l = {25}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17932 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17932(FieldsRequested fieldsRequested, Continuation<? super C17932> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17932(this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object wishlist = wishlistService.getWishlist(fieldsRequested, null, this);
            return wishlist == objF ? objF : wishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17932) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getCurrentWishlistForStore$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getCurrentWishlistForStore$2", f = "WishlistController.kt", l = {38}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17942 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ SortType $sort;
        final /* synthetic */ String $storeCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17942(FieldsRequested fieldsRequested, SortType sortType, String str, Continuation<? super C17942> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
            this.$sort = sortType;
            this.$storeCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17942(this.$fields, this.$sort, this.$storeCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            String str = this.$storeCode;
            this.label = 1;
            Object wishlistStore = wishlistService.getWishlistStore(fieldsRequested, code, str, this);
            return wishlistStore == objF ? objF : wishlistStore;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17942) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getSaveForLater$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getSaveForLater$2", f = "WishlistController.kt", l = {242}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17952 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ SortType $sort;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17952(FieldsRequested fieldsRequested, SortType sortType, Continuation<? super C17952> continuation) {
            super(1, continuation);
            this.$fields = fieldsRequested;
            this.$sort = sortType;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17952(this.$fields, this.$sort, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            FieldsRequested fieldsRequested = this.$fields;
            SortType sortType = this.$sort;
            String code = sortType != null ? sortType.getCode() : null;
            this.label = 1;
            Object saveForLater = wishlistService.getSaveForLater(fieldsRequested, code, this);
            return saveForLater == objF ? objF : saveForLater;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17952) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getSharedWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getSharedWishlist$2", f = "WishlistController.kt", l = {222}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17962 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17962(String str, String str2, Continuation<? super C17962> continuation) {
            super(1, continuation);
            this.$code = str;
            this.$token = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17962(this.$code, this.$token, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            String str = this.$code;
            String str2 = this.$token;
            FieldsRequested fieldsRequested = FieldsRequested.FULL;
            this.label = 1;
            Object sharedWishlist = wishlistService.getSharedWishlist(str, str2, fieldsRequested, null, this);
            return sharedWishlist == objF ? objF : sharedWishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17962) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getWishlist$2", f = "WishlistController.kt", l = {R.styleable.AppCompatTheme_colorControlActivated, R.styleable.AppCompatTheme_colorSwitchThumbNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17972 extends m implements l<Continuation<? super y<Wishlist>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ SortType $sort;
        int label;
        final /* synthetic */ WishlistController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17972(String str, WishlistController wishlistController, FieldsRequested fieldsRequested, SortType sortType, Continuation<? super C17972> continuation) {
            super(1, continuation);
            this.$code = str;
            this.this$0 = wishlistController;
            this.$fields = fieldsRequested;
            this.$sort = sortType;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return new C17972(this.$code, this.this$0, this.$fields, this.$sort, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (r6 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        
            if (r6 == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r6)
                goto L55
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                l30.v.b(r6)
                goto L39
            L1e:
                l30.v.b(r6)
                java.lang.String r6 = r5.$code
                r1 = 0
                if (r6 == 0) goto L3c
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                java.lang.String r2 = r5.$code
                com.ovolab.asw.consumer2.network.services.FieldsRequested r4 = r5.$fields
                r5.label = r3
                java.lang.Object r6 = r6.getWishlist(r2, r4, r1, r5)
                if (r6 != r0) goto L39
                goto L54
            L39:
                gk0.y r6 = (gk0.y) r6
                return r6
            L3c:
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r6 = r5.this$0
                com.ovolab.asw.consumer2.network.services.WishlistService r6 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.access$getService$p(r6)
                com.ovolab.asw.consumer2.network.services.FieldsRequested r3 = r5.$fields
                com.ovolab.asw.consumer2.network.model.SortType r4 = r5.$sort
                if (r4 == 0) goto L4c
                java.lang.String r1 = r4.getCode()
            L4c:
                r5.label = r2
                java.lang.Object r6 = r6.getWishlist(r3, r1, r5)
                if (r6 != r0) goto L55
            L54:
                return r0
            L55:
                gk0.y r6 = (gk0.y) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.WishlistController.C17972.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<Wishlist>> continuation) {
            return ((C17972) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$getWishlistPaginated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$getWishlistPaginated$2", f = "WishlistController.kt", l = {256}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishlistPaginatedResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17982 extends m implements l<Continuation<? super y<WishlistPaginatedResponse>>, Object> {
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $wishlistCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17982(String str, Integer num, Integer num2, FieldsRequested fieldsRequested, Continuation<? super C17982> continuation) {
            super(1, continuation);
            this.$wishlistCode = str;
            this.$currentPage = num;
            this.$pageSize = num2;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17982(this.$wishlistCode, this.$currentPage, this.$pageSize, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            String str = this.$wishlistCode;
            Integer num = this.$currentPage;
            Integer num2 = this.$pageSize;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object wishlistPaginated = wishlistService.getWishlistPaginated(str, num, num2, fieldsRequested, this);
            return wishlistPaginated == objF ? objF : wishlistPaginated;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<WishlistPaginatedResponse>> continuation) {
            return ((C17982) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$shareWishlist$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$shareWishlist$2", f = "WishlistController.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/ShareWishlist;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17992 extends m implements l<Continuation<? super y<ShareWishlist>>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $wishlistCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17992(String str, String str2, Continuation<? super C17992> continuation) {
            super(1, continuation);
            this.$email = str;
            this.$wishlistCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C17992(this.$email, this.$wishlistCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            ShareWishlistRequest shareWishlistRequest = new ShareWishlistRequest(this.$email);
            FieldsRequested fieldsRequested = FieldsRequested.FULL;
            String str = this.$wishlistCode;
            this.label = 1;
            Object objShareWishlist = wishlistService.shareWishlist(str, fieldsRequested, shareWishlistRequest, this);
            return objShareWishlist == objF ? objF : objShareWishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ShareWishlist>> continuation) {
            return ((C17992) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$toggleWishlistPrivacy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$toggleWishlistPrivacy$2", f = "WishlistController.kt", l = {176}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C18002 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ boolean $private;
        final /* synthetic */ String $wishlistCode;
        final /* synthetic */ String $wishlistName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18002(String str, boolean z11, String str2, Continuation<? super C18002> continuation) {
            super(1, continuation);
            this.$wishlistCode = str;
            this.$private = z11;
            this.$wishlistName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C18002(this.$wishlistCode, this.$private, this.$wishlistName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            String str = this.$wishlistCode;
            Wishlist wishlist = new Wishlist(this.$wishlistCode, null, null, kotlin.coroutines.jvm.internal.b.a(this.$private), null, this.$wishlistName, null, null, null, 470, null);
            this.label = 1;
            Object objUpdateWishlist = wishlistService.updateWishlist(str, wishlist, this);
            return objUpdateWishlist == objF ? objF : objUpdateWishlist;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C18002) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.WishlistController$updateProductReservationStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WishlistController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.WishlistController$updateProductReservationStatus$2", f = "WishlistController.kt", l = {194}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C18012 extends m implements l<Continuation<? super y<WishListEntry>>, Object> {
        final /* synthetic */ boolean $isReserved;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $token;
        final /* synthetic */ String $wishlistCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18012(String str, String str2, boolean z11, String str3, Continuation<? super C18012> continuation) {
            super(1, continuation);
            this.$productCode = str;
            this.$wishlistCode = str2;
            this.$isReserved = z11;
            this.$token = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return WishlistController.this.new C18012(this.$productCode, this.$wishlistCode, this.$isReserved, this.$token, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            WishlistService wishlistService = WishlistController.this.service;
            FieldsRequested fieldsRequested = FieldsRequested.FULL;
            String str = this.$productCode;
            String str2 = this.$wishlistCode;
            boolean z11 = this.$isReserved;
            String str3 = this.$token;
            this.label = 1;
            Object objUpdateProductReservationStatus = wishlistService.updateProductReservationStatus(str, str2, z11, str3, fieldsRequested, this);
            return objUpdateProductReservationStatus == objF ? objF : objUpdateProductReservationStatus;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<WishListEntry>> continuation) {
            return ((C18012) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public WishlistController(WishlistService service) {
        s.i(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object addAllWishlistEntriesToCart$default(WishlistController wishlistController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.BASIC;
        }
        return wishlistController.addAllWishlistEntriesToCart(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object addProduct$default(WishlistController wishlistController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        return wishlistController.addProduct(str, str2, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object createWishlist$default(WishlistController wishlistController, FieldsRequested fieldsRequested, String str, Boolean bool, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.BASIC;
        }
        if ((i11 & 4) != 0) {
            bool = Boolean.FALSE;
        }
        return wishlistController.createWishlist(fieldsRequested, str, bool, continuation);
    }

    public static /* synthetic */ Object deleteProduct$default(WishlistController wishlistController, String str, String str2, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.BASIC;
        }
        return wishlistController.deleteProduct(str, str2, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object editProductQuantity$default(WishlistController wishlistController, String str, String str2, int i11, FieldsRequested fieldsRequested, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = null;
        }
        if ((i12 & 8) != 0) {
            fieldsRequested = FieldsRequested.BASIC;
        }
        return wishlistController.editProductQuantity(str, str2, i11, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getCurrentWishlist$default(WishlistController wishlistController, String str, boolean z11, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return wishlistController.getCurrentWishlist(str, z11, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object getCurrentWishlistForStore$default(WishlistController wishlistController, FieldsRequested fieldsRequested, SortType sortType, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 2) != 0) {
            sortType = null;
        }
        return wishlistController.getCurrentWishlistForStore(fieldsRequested, sortType, str, continuation);
    }

    public static /* synthetic */ Object getSaveForLater$default(WishlistController wishlistController, FieldsRequested fieldsRequested, SortType sortType, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 2) != 0) {
            sortType = null;
        }
        return wishlistController.getSaveForLater(fieldsRequested, sortType, continuation);
    }

    public static /* synthetic */ Object getWishlist$default(WishlistController wishlistController, String str, FieldsRequested fieldsRequested, SortType sortType, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.FULL;
        }
        if ((i11 & 4) != 0) {
            sortType = null;
        }
        return wishlistController.getWishlist(str, fieldsRequested, sortType, continuation);
    }

    public static /* synthetic */ Object getWishlistPaginated$default(WishlistController wishlistController, FieldsRequested fieldsRequested, String str, Integer num, Integer num2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fieldsRequested = FieldsRequested.LIGHT;
        }
        if ((i11 & 4) != 0) {
            num = 0;
        }
        if ((i11 & 8) != 0) {
            num2 = 20;
        }
        Integer num3 = num;
        return wishlistController.getWishlistPaginated(fieldsRequested, str, num3, num2, continuation);
    }

    public static /* synthetic */ Object updateProductReservationStatus$default(WishlistController wishlistController, String str, String str2, String str3, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        return wishlistController.updateProductReservationStatus(str, str2, str3, z11, continuation);
    }

    public final Object addAllWishlistEntriesToCart(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<WishlistResponse, y<WishlistResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, fieldsRequested, null), continuation);
    }

    public final Object addProduct(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<WishlistResponse, y<WishlistResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17872(str, this, str2, fieldsRequested, null), continuation);
    }

    public final Object createWishlist(FieldsRequested fieldsRequested, String str, Boolean bool, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17882(fieldsRequested, str, bool, null), continuation);
    }

    public final Object deleteProduct(String str, String str2, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17892(str, this, str2, fieldsRequested, null), continuation);
    }

    public final Object deleteWishlist(String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17902(str, null), continuation);
    }

    public final Object editProductQuantity(String str, String str2, int i11, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17912(str, this, str2, i11, fieldsRequested, null), continuation);
    }

    public final Object getAllWishlists(Continuation<? super ResponseApi<WishlistsResponse, y<WishlistsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17922(null), continuation);
    }

    public final Object getCurrentWishlist(String str, boolean z11, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17932(fieldsRequested, null), continuation);
    }

    public final Object getCurrentWishlistForStore(FieldsRequested fieldsRequested, SortType sortType, String str, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17942(fieldsRequested, sortType, str, null), continuation);
    }

    public final Object getSaveForLater(FieldsRequested fieldsRequested, SortType sortType, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17952(fieldsRequested, sortType, null), continuation);
    }

    public final Object getSharedWishlist(String str, String str2, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17962(str, str2, null), continuation);
    }

    public final Object getWishlist(String str, FieldsRequested fieldsRequested, SortType sortType, Continuation<? super ResponseApi<Wishlist, y<Wishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17972(str, this, fieldsRequested, sortType, null), continuation);
    }

    public final Object getWishlistPaginated(FieldsRequested fieldsRequested, String str, Integer num, Integer num2, Continuation<? super ResponseApi<WishlistPaginatedResponse, y<WishlistPaginatedResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17982(str, num, num2, fieldsRequested, null), continuation);
    }

    public final Object shareWishlist(String str, String str2, Continuation<? super ResponseApi<ShareWishlist, y<ShareWishlist>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17992(str2, str, null), continuation);
    }

    public final Object toggleWishlistPrivacy(String str, String str2, boolean z11, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C18002(str, z11, str2, null), continuation);
    }

    public final Object updateProductReservationStatus(String str, String str2, String str3, boolean z11, Continuation<? super ResponseApi<WishListEntry, y<WishListEntry>>> continuation) {
        return NetworkCallsKt.callNetwork(new C18012(str, str2, z11, str3, null), continuation);
    }
}
