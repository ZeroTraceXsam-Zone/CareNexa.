INSERT INTO departments(name,description) VALUES ('Cardiology','Heart and cardiovascular care'),('Neurology','Brain and nervous system care'),('General Medicine','Primary and preventive care'),('Pediatrics','Child and adolescent care') ON CONFLICT DO NOTHING;
INSERT INTO specializations(name) VALUES ('Cardiologist'),('Neurologist'),('General Physician'),('Pediatrician') ON CONFLICT DO NOTHING;
