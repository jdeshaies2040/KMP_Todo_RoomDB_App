package com.jp.kmp.tutorial

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App((getDatabaseBuilder.setDriver(BundledSQLiteDriver()).build() as TodoDb)) }