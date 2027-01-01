package me.skepr.quicktask;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Voice.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lme/skepr/quicktask/LiveSpeech;", "", "ctx", "Landroid/content/Context;", "onText", "Lkotlin/Function1;", "", "", "onError", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "recognizer", "Landroid/speech/SpeechRecognizer;", "listening", "", "isAvailable", "start", "stop", "release", "errorText", "error", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LiveSpeech {
    private final Context ctx;
    private boolean listening;
    private final Function1<? super String, Unit> onError;
    private final Function1<? super String, Unit> onText;
    private SpeechRecognizer recognizer;

    /* JADX INFO: Access modifiers changed from: private */
    public final String errorText(int error) {
        if (error == 1 || error == 2) {
            return "محرك الكلام محتاج نت أو مش متاح";
        }
        switch (error) {
            case 6:
            case 7:
                return "مسمعتش كلام واضح";
            case 8:
                return "المحرك مشغول";
            case 9:
                return "إذن المايك مرفوض";
            default:
                return "تحويل الكلام لنص مش متاح دلوقتي";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveSpeech(Context ctx, Function1<? super String, Unit> onText, Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(onText, "onText");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.ctx = ctx;
        this.onText = onText;
        this.onError = onError;
    }

    public final boolean isAvailable() {
        return SpeechRecognizer.isRecognitionAvailable(this.ctx);
    }

    public final void start() {
        if (!isAvailable()) {
            this.onError.invoke("محرك تحويل الكلام لنص مش متاح على الجهاز");
            return;
        }
        try {
            SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this.ctx);
            this.recognizer = createSpeechRecognizer;
            if (createSpeechRecognizer != null) {
                createSpeechRecognizer.setRecognitionListener(new RecognitionListener() { // from class: me.skepr.quicktask.LiveSpeech$start$1
                    @Override // android.speech.RecognitionListener
                    public void onBeginningOfSpeech() {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onBufferReceived(byte[] buffer) {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onEndOfSpeech() {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onEvent(int eventType, Bundle params) {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onReadyForSpeech(Bundle params) {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onRmsChanged(float rmsdB) {
                    }

                    @Override // android.speech.RecognitionListener
                    public void onError(int error) {
                        Function1 function1;
                        String errorText;
                        LiveSpeech.this.listening = false;
                        function1 = LiveSpeech.this.onError;
                        errorText = LiveSpeech.this.errorText(error);
                        function1.invoke(errorText);
                    }

                    @Override // android.speech.RecognitionListener
                    public void onResults(Bundle results) {
                        Function1 function1;
                        ArrayList<String> stringArrayList;
                        String str = (results == null || (stringArrayList = results.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                        String str2 = str;
                        if (!(str2 == null || StringsKt.isBlank(str2))) {
                            function1 = LiveSpeech.this.onText;
                            function1.invoke(str);
                        }
                        LiveSpeech.this.listening = false;
                    }

                    @Override // android.speech.RecognitionListener
                    public void onPartialResults(Bundle partialResults) {
                        Function1 function1;
                        ArrayList<String> stringArrayList;
                        String str = (partialResults == null || (stringArrayList = partialResults.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                        String str2 = str;
                        if (str2 == null || StringsKt.isBlank(str2)) {
                            return;
                        }
                        function1 = LiveSpeech.this.onText;
                        function1.invoke(str);
                    }
                });
            }
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", "ar-EG");
            intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", "ar-EG");
            intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
            intent.putExtra("android.speech.extra.MAX_RESULTS", 1);
            SpeechRecognizer speechRecognizer = this.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(intent);
            }
            this.listening = true;
        } catch (Exception unused) {
            this.onError.invoke("مش قادر أبدأ تحويل الكلام لنص");
        }
    }

    public final void stop() {
        SpeechRecognizer speechRecognizer;
        try {
            if (!this.listening || (speechRecognizer = this.recognizer) == null) {
                return;
            }
            speechRecognizer.stopListening();
        } catch (Exception unused) {
        }
    }

    public final void release() {
        try {
            SpeechRecognizer speechRecognizer = this.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
            }
        } catch (Exception unused) {
        }
        this.recognizer = null;
    }
}
