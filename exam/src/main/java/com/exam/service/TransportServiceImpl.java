package com.exam.service;

import com.exam.model.Transport;
import com.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public String addTransport(Transport transport) {
        if (transport.getTransportId() == null || transport.getTransportId().trim().isEmpty()) {
            return "FAILED: Transport ID must not be null or empty!";
        }
        if (transportRepository.existsById(transport.getTransportId())) {
            return "FAILED: Transport ID [ " + transport.getTransportId() + " ] already exists!";
        }
        transportRepository.save(transport);
        return "SUCCESS: Transport Added with ID [ " + transport.getTransportId() + " ]";
    }

    @Override
    public String deleteTransport(String transportId) {
        if (transportId == null || transportId.trim().isEmpty()) {
            return "FAILED: Transport ID must not be null or empty!";
        }
        if (!transportRepository.existsById(transportId)) {
            return "FAILED: Transport ID [ " + transportId + " ] not found!";
        }
        transportRepository.deleteById(transportId);
        return "SUCCESS: Transport with ID [ " + transportId + " ] Deleted Successfully!";
    }
}
