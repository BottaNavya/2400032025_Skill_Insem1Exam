package com.exam.service;

import com.exam.model.Transport;

public interface TransportService {
    String addTransport(Transport transport);
    String deleteTransport(String transportId);
}
