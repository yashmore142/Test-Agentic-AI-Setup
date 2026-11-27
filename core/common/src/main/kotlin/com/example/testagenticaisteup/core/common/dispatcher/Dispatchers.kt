package com.example.testagenticaisteup.core.common.dispatcher

import javax.inject.Qualifier

/** `Dispatchers.IO` — disk and network work. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher

/** `Dispatchers.Default` — CPU-bound work. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DefaultDispatcher

/** `Dispatchers.Main` — UI work. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainDispatcher

/** Application-wide `CoroutineScope` (SupervisorJob + Default) for work that must outlive a screen. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApplicationScope
